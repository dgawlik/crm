# Model relacji encji CRM

```text
Customer (1) ────< Contact (0..*)
Customer (1) ────< Opportunity (0..*)
```

## Customer

| Pole | Typ | Reguła |
|---|---|---|
| `id` | UUID | Klucz główny, generowany przez aplikację |
| `name` | text | Wymagane, maks. 200 znaków |
| `email` | text | Wymagane, poprawny i unikalny adres e-mail |
| `status` | enum | `ACTIVE` lub `INACTIVE`; nowy klient jest `ACTIVE` |
| `createdAt` | timestamptz | Wymagane, ustawiane przez aplikację |

## Contact

| Pole | Typ | Reguła |
|---|---|---|
| `id` | UUID | Klucz główny, generowany przez aplikację |
| `customerId` | UUID | Wymagany klucz obcy do `customers.id` |
| `firstName` | text | Wymagane, maks. 100 znaków |
| `lastName` | text | Wymagane, maks. 100 znaków |
| `email` | text | Wymagane, poprawny adres e-mail |
| `createdAt` | timestamptz | Wymagane, ustawiane przez aplikację |

## Opportunity

| Pole | Typ | Reguła |
|---|---|---|
| `id` | UUID | Klucz główny, generowany przez aplikację |
| `customerId` | UUID | Wymagany klucz obcy do `customers.id` |
| `name` | text | Wymagane, maks. 200 znaków |
| `expectedValue` | decimal(19,2) | Dodatnia wartość pieniężna |
| `stage` | enum | `LEAD`, `QUALIFIED`, `PROPOSAL`, `WON`, `LOST`; nowa szansa ma `LEAD` |
| `createdAt` | timestamptz | Wymagane, ustawiane przez aplikację |

Usunięcie klienta nie jest częścią obecnego zakresu. Klucze obce chronią spójność kontaktów i szans sprzedaży.

