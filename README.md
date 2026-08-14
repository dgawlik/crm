# CRM

Niewielka, niestandardowa aplikacja CRM oparta na Spring Boot i **Spring Data JDBC**.

## Zakres pierwszej wersji

- rejestracja firmy-klienta;
- dodawanie osoby kontaktowej dla istniejącego klienta;
- tworzenie szansy sprzedaży dla aktywnego klienta.

Wymagania, relacje encji oraz przypadki użycia są opisane przed kodem w katalogu [`specs`](specs):

- [`specs/entity-relationships.md`](specs/entity-relationships.md)
- [`specs/user-stories`](specs/user-stories)
- [`specs/use-cases`](specs/use-cases)

## Uruchomienie

Aplikacja wymaga PostgreSQL. Ustaw standardowe właściwości Springa, na przykład w PowerShell:

```powershell
$env:SPRING_DATASOURCE_URL = 'jdbc:postgresql://localhost:5432/crm'
$env:SPRING_DATASOURCE_USERNAME = 'crm'
$env:SPRING_DATASOURCE_PASSWORD = 'crm'
.\gradlew.bat bootRun
```

Liquibase automatycznie tworzy tabele przy starcie. Endpointy `/api/**` są dostępne bez uwierzytelnienia w tej wersji bazowej.

## API

### Rejestracja klienta

```http
POST /api/customers
Content-Type: application/json

{"name":"Example Ltd","email":"sales@example.com"}
```

### Dodanie kontaktu

```http
POST /api/customers/{customerId}/contacts
Content-Type: application/json

{"firstName":"Ada","lastName":"Lovelace","email":"ada@example.com"}
```

### Utworzenie szansy sprzedaży

```http
POST /api/customers/{customerId}/opportunities
Content-Type: application/json

{"name":"Annual renewal","expectedValue":1500.00}
```

Poprawne żądania zwracają `201 Created`. Błędy biznesowe mają ujednoliconą postać z kodem `VALIDATION_ERROR`, `CUSTOMER_EMAIL_ALREADY_EXISTS`, `CUSTOMER_NOT_FOUND` albo `CUSTOMER_IS_INACTIVE`.

## Testy

Testy używają efemerycznej bazy H2 w trybie zgodności PostgreSQL, dlatego nie wymagają Dockera:

```powershell
.\gradlew.bat test
```

