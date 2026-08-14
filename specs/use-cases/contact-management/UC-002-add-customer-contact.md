# UC-002 — Dodanie kontaktu klienta

- **Źródłowa user story:** `US-002-add-customer-contact`
- **Aktor:** pracownik sprzedaży
- **Punkt wejścia:** `POST /api/customers/{customerId}/contacts`

## Dane wejściowe

`customerId` z adresu, `firstName`, `lastName`, `email`

## Ścieżka podstawowa

1. Aktor przesyła dane kontaktu dla klienta.
2. System waliduje UUID klienta, dane osobowe i format e-maila.
3. System odczytuje klienta o wskazanym identyfikatorze.
4. System tworzy kontakt z UUID i bieżącym czasem UTC.
5. System zapisuje kontakt i zwraca `201 Created` z reprezentacją kontaktu.

## Ścieżki alternatywne

- **A1 — niepoprawne dane:** w kroku 2 identyfikator jest nieprawidłowy, pole osobowe puste/za długie lub e-mail niepoprawny; system zwraca `400 Bad Request` i kod `VALIDATION_ERROR`.
- **A2 — klient nie istnieje:** w kroku 3 klient nie został znaleziony; system zwraca `404 Not Found` i kod `CUSTOMER_NOT_FOUND`.

## Reguły testów

Testy pokrywają ścieżkę podstawową oraz A1 i A2.

