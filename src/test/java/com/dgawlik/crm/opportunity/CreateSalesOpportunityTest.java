package com.dgawlik.crm.opportunity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import com.dgawlik.crm.common.CrmException;
import com.dgawlik.crm.customer.Customer;
import com.dgawlik.crm.customer.CustomerRepository;
import com.dgawlik.crm.customer.CustomerStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreateSalesOpportunityTest {

    private static final Instant NOW = Instant.parse("2026-08-14T10:15:30Z");

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private OpportunityRepository opportunityRepository;

    @Captor
    private ArgumentCaptor<Opportunity> opportunityCaptor;

    @Test
    void createsLeadOpportunityForActiveCustomer() {
        UUID customerId = UUID.randomUUID();
        CreateSalesOpportunity useCase = new CreateSalesOpportunity(customerRepository,
                opportunityRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer(customerId, CustomerStatus.ACTIVE)));
        when(opportunityRepository.save(any(Opportunity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Opportunity result = useCase.execute(customerId,
                new CreateSalesOpportunity.Command("  Renewal  ", new BigDecimal("1500.00")));

        verify(opportunityRepository).save(opportunityCaptor.capture());
        Opportunity saved = opportunityCaptor.getValue();
        assertThat(result).isEqualTo(saved);
        assertThat(saved.id()).isNotNull();
        assertThat(saved.customerId()).isEqualTo(customerId);
        assertThat(saved.name()).isEqualTo("Renewal");
        assertThat(saved.expectedValue()).isEqualByComparingTo("1500.00");
        assertThat(saved.stage()).isEqualTo(OpportunityStage.LEAD);
        assertThat(saved.createdAt()).isEqualTo(NOW);
    }

    @Test
    void rejectsInvalidOpportunityBeforeLookingUpCustomer() {
        CreateSalesOpportunity useCase = new CreateSalesOpportunity(customerRepository,
                opportunityRepository, Clock.systemUTC());

        assertThatThrownBy(() -> useCase.execute(UUID.randomUUID(),
                new CreateSalesOpportunity.Command("Renewal", BigDecimal.ZERO)))
                .isInstanceOf(CrmException.class)
                .extracting(exception -> ((CrmException) exception).code())
                .isEqualTo(CrmException.Code.VALIDATION_ERROR);

        verifyNoInteractions(customerRepository, opportunityRepository);
    }

    @Test
    void rejectsOpportunityForUnknownCustomerWithoutSaving() {
        UUID customerId = UUID.randomUUID();
        CreateSalesOpportunity useCase = new CreateSalesOpportunity(customerRepository,
                opportunityRepository, Clock.systemUTC());
        when(customerRepository.findById(customerId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(customerId,
                new CreateSalesOpportunity.Command("Renewal", BigDecimal.ONE)))
                .isInstanceOf(CrmException.class)
                .extracting(exception -> ((CrmException) exception).code())
                .isEqualTo(CrmException.Code.CUSTOMER_NOT_FOUND);

        verify(opportunityRepository, never()).save(any());
    }

    @Test
    void rejectsOpportunityForInactiveCustomerWithoutSaving() {
        UUID customerId = UUID.randomUUID();
        CreateSalesOpportunity useCase = new CreateSalesOpportunity(customerRepository,
                opportunityRepository, Clock.systemUTC());
        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer(customerId, CustomerStatus.INACTIVE)));

        assertThatThrownBy(() -> useCase.execute(customerId,
                new CreateSalesOpportunity.Command("Renewal", BigDecimal.ONE)))
                .isInstanceOf(CrmException.class)
                .extracting(exception -> ((CrmException) exception).code())
                .isEqualTo(CrmException.Code.CUSTOMER_IS_INACTIVE);

        verify(opportunityRepository, never()).save(any());
    }

    private Customer customer(UUID id, CustomerStatus status) {
        return new Customer(id, true, "Example Ltd", "sales@example.com", status, NOW);
    }
}

