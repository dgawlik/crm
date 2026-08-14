package com.dgawlik.crm.contact;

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
import java.util.UUID;

import com.dgawlik.crm.common.CrmException;
import com.dgawlik.crm.customer.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AddCustomerContactTest {

    private static final Instant NOW = Instant.parse("2026-08-14T10:15:30Z");

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private ContactRepository contactRepository;

    @Captor
    private ArgumentCaptor<Contact> contactCaptor;

    @Test
    void addsContactForExistingCustomer() {
        UUID customerId = UUID.randomUUID();
        AddCustomerContact useCase = new AddCustomerContact(customerRepository, contactRepository,
                Clock.fixed(NOW, ZoneOffset.UTC));
        when(customerRepository.existsById(customerId)).thenReturn(true);
        when(contactRepository.save(any(Contact.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Contact result = useCase.execute(customerId,
                new AddCustomerContact.Command("  Ada ", " Lovelace ", "ADA@EXAMPLE.COM"));

        verify(contactRepository).save(contactCaptor.capture());
        Contact saved = contactCaptor.getValue();
        assertThat(result).isEqualTo(saved);
        assertThat(saved.id()).isNotNull();
        assertThat(saved.customerId()).isEqualTo(customerId);
        assertThat(saved.firstName()).isEqualTo("Ada");
        assertThat(saved.lastName()).isEqualTo("Lovelace");
        assertThat(saved.email()).isEqualTo("ada@example.com");
        assertThat(saved.createdAt()).isEqualTo(NOW);
    }

    @Test
    void rejectsInvalidContactBeforeLookingUpCustomer() {
        AddCustomerContact useCase = new AddCustomerContact(customerRepository, contactRepository,
                Clock.systemUTC());

        assertThatThrownBy(() -> useCase.execute(UUID.randomUUID(),
                new AddCustomerContact.Command("", "Lovelace", "ada@example.com")))
                .isInstanceOf(CrmException.class)
                .extracting(exception -> ((CrmException) exception).code())
                .isEqualTo(CrmException.Code.VALIDATION_ERROR);

        verifyNoInteractions(customerRepository, contactRepository);
    }

    @Test
    void rejectsContactForUnknownCustomerWithoutSaving() {
        UUID customerId = UUID.randomUUID();
        AddCustomerContact useCase = new AddCustomerContact(customerRepository, contactRepository,
                Clock.systemUTC());
        when(customerRepository.existsById(customerId)).thenReturn(false);

        assertThatThrownBy(() -> useCase.execute(customerId,
                new AddCustomerContact.Command("Ada", "Lovelace", "ada@example.com")))
                .isInstanceOf(CrmException.class)
                .extracting(exception -> ((CrmException) exception).code())
                .isEqualTo(CrmException.Code.CUSTOMER_NOT_FOUND);

        verify(contactRepository, never()).save(any());
    }
}

