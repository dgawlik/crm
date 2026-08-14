package com.dgawlik.crm.customer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import com.dgawlik.crm.common.CrmException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RegisterCustomerTest {

    private static final Instant NOW = Instant.parse("2026-08-14T10:15:30Z");

    @Mock
    private CustomerRepository customerRepository;

    @Captor
    private ArgumentCaptor<Customer> customerCaptor;

    @Test
    void registersAnActiveCustomerWhenInputIsValid() {
        RegisterCustomer useCase = new RegisterCustomer(customerRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        when(customerRepository.existsByEmailIgnoreCase("sales@example.com")).thenReturn(false);
        when(customerRepository.save(any(Customer.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Customer result = useCase.execute(new RegisterCustomer.Command("  Example Ltd  ", "SALES@EXAMPLE.COM"));

        verify(customerRepository).save(customerCaptor.capture());
        Customer saved = customerCaptor.getValue();
        assertThat(result).isEqualTo(saved);
        assertThat(saved.id).isNotNull();
        assertThat(saved.name).isEqualTo("Example Ltd");
        assertThat(saved.email).isEqualTo("sales@example.com");
        assertThat(saved.status).isEqualTo(CustomerStatus.ACTIVE);
        assertThat(saved.createdAt).isEqualTo(NOW);
    }

    @Test
    void rejectsInvalidInputWithoutAccessingPersistence() {
        RegisterCustomer useCase = new RegisterCustomer(customerRepository, Clock.systemUTC());

        assertThatThrownBy(() -> useCase.execute(new RegisterCustomer.Command(" ", "invalid")))
                .isInstanceOf(CrmException.class)
                .extracting(exception -> ((CrmException) exception).code())
                .isEqualTo(CrmException.Code.VALIDATION_ERROR);

        verifyNoInteractions(customerRepository);
    }

    @Test
    void rejectsDuplicateEmailWithoutSavingAnotherCustomer() {
        RegisterCustomer useCase = new RegisterCustomer(customerRepository, Clock.systemUTC());
        when(customerRepository.existsByEmailIgnoreCase("sales@example.com")).thenReturn(true);

        assertThatThrownBy(() -> useCase.execute(new RegisterCustomer.Command("Example Ltd", "sales@example.com")))
                .isInstanceOf(CrmException.class)
                .extracting(exception -> ((CrmException) exception).code())
                .isEqualTo(CrmException.Code.CUSTOMER_EMAIL_ALREADY_EXISTS);

        verify(customerRepository, never()).save(any());
    }
}

