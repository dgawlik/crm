# UC-003 — Utworzenie szansy sprzedaży

- **Źródłowa user story:** `US-003-create-sales-opportunity`
- **Aktor:** pracownik sprzedaży
- **Punkt wejścia:** `POST /api/customers/{customerId}/opportunities`

## Dane wejściowe

`customerId` z adresu, `name`, `expectedValue`

## Ścieżka podstawowa

1. Aktor przesyła dane szansy sprzedaży dla klienta.
2. System waliduje UUID klienta, niepusty tytuł oraz dodatnią kwotę.
3. System odczytuje klienta i potwierdza, że jest `ACTIVE`.
4. System tworzy szansę z UUID, etapem `LEAD` i bieżącym czasem UTC.
5. System zapisuje szansę i zwraca `201 Created` z reprezentacją szansy.

## Ścieżki alternatywne

- **A1 — niepoprawne dane:** w kroku 2 identyfikator jest nieprawidłowy, nazwa pusta/za długa lub wartość nie jest dodatnia; system zwraca `400 Bad Request` i kod `VALIDATION_ERROR`.
- **A2 — klient nie istnieje:** w kroku 3 klient nie został znaleziony; system zwraca `404 Not Found` i kod `CUSTOMER_NOT_FOUND`.
- **A3 — klient nieaktywny:** w kroku 3 klient ma status `INACTIVE`; system zwraca `409 Conflict` i kod `CUSTOMER_IS_INACTIVE`.

## Reguły testów

Testy pokrywają ścieżkę podstawową oraz A1, A2 i A3.

