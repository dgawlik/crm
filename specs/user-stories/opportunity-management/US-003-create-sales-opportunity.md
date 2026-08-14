# US-003 — Utworzenie szansy sprzedaży

**Jako** pracownik sprzedaży  
**chcę** zarejestrować szansę sprzedaży dla aktywnego klienta  
**aby** śledzić oczekiwany przychód i etap sprzedaży.

## Kryteria akceptacji

1. Użytkownik wskazuje aktywnego klienta oraz podaje niepusty tytuł i dodatnią kwotę prognozowaną.
2. System zapisuje szansę w etapie `LEAD` i zwraca jej identyfikator, dane oraz czas utworzenia.
3. Utworzenie szansy dla nieistniejącego lub nieaktywnego klienta jest odrzucone.
4. Pusty tytuł lub kwota mniejsza bądź równa zero są odrzucane.

## Powiązanie

- Use case: `UC-003-create-sales-opportunity`
- Kod: `CreateSalesOpportunity`, `OpportunityController`
- Test: `CreateSalesOpportunityTest`

