# UC-001 — Rejestracja klienta

- **Źródłowa user story:** `US-001-register-customer`
- **Aktor:** pracownik sprzedaży
- **Punkt wejścia:** `POST /api/customers`

## Dane wejściowe

`name`, `email`

## Ścieżka podstawowa

1. Aktor przesyła nazwę firmy i e-mail.
2. System waliduje obowiązkową nazwę oraz format e-maila.
3. System sprawdza, czy e-mail nie należy już do klienta.
4. System tworzy klienta z UUID, statusem `ACTIVE` i bieżącym czasem UTC.
5. System zapisuje klienta i zwraca `201 Created` z reprezentacją klienta.

## Ścieżki alternatywne

- **A1 — niepoprawne dane:** w kroku 2 pusty/za długi `name` albo niepoprawny `email`; system zwraca `400 Bad Request` i kod `VALIDATION_ERROR`.
- **A2 — duplikat e-maila:** w kroku 3 istnieje klient z e-mailem (porównanie bez rozróżniania wielkości liter); system zwraca `409 Conflict` i kod `CUSTOMER_EMAIL_ALREADY_EXISTS`.

## Reguły testów

Testy pokrywają ścieżkę podstawową oraz A1 i A2.

