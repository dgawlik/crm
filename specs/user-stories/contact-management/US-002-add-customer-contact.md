# US-002 — Dodanie kontaktu klienta

**Jako** pracownik sprzedaży  
**chcę** dodać osobę kontaktową do istniejącego klienta  
**aby** znać właściwy punkt kontaktu przy rozmowach handlowych.

## Kryteria akceptacji

1. Użytkownik wskazuje istniejącego klienta oraz podaje imię, nazwisko i poprawny e-mail kontaktu.
2. System zapisuje kontakt powiązany z tym klientem i zwraca jego identyfikator oraz dane.
3. Dodanie kontaktu dla nieistniejącego klienta jest odrzucone.
4. Puste dane osobowe albo niepoprawny e-mail są odrzucane.

## Powiązanie

- Use case: `UC-002-add-customer-contact`
- Kod: `AddCustomerContact`, `ContactController`
- Test: `AddCustomerContactTest`

