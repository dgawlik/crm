# US-001 — Rejestracja klienta

**Jako** pracownik sprzedaży  
**chcę** zarejestrować firmę jako klienta CRM  
**aby** móc prowadzić dla niej kontakty i sprzedaż.

## Kryteria akceptacji

1. Użytkownik podaje niepustą nazwę firmy oraz unikalny adres e-mail.
2. System zapisuje klienta ze statusem `ACTIVE` i zwraca jego identyfikator, dane oraz czas utworzenia.
3. Próba rejestracji z pustą nazwą lub niepoprawnym e-mailem jest odrzucona.
4. Próba rejestracji e-maila przypisanego już do klienta jest odrzucona bez utworzenia duplikatu.

## Powiązanie

- Use case: `UC-001-register-customer`
- Kod: `RegisterCustomer`, `CustomerController`
- Test: `RegisterCustomerTest`

