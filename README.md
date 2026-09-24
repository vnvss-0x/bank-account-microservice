# Bank Account Microservice

A Spring Boot microservice for managing bank accounts, built with Spring Data JPA, Spring Data REST, and an in-memory H2 database.

## Architecture

The project follows a layered architecture under `com.makhlouk.bankaccountservice`:

- **`entities/`**: JPA entity (`BankAccount`) and Spring Data REST projection (`AccountProjection`).
- **`enums/`**: Account classification (`AccountType`: `CURRENT_ACCOUNT`, `SAVING_ACCOUNT`).
- **`repositories/`**: `BankAccountRepository` extending `JpaRepository` and exposed via `@RepositoryRestResource` with custom `/byType` search endpoint.
- **`dto/`**: Request and response payloads (`BankAccountRequestDTO`, `BankAccountResponseDTO`).
- **`mappers/`**: `AccountMapper` for converting domain entities into response DTOs.
- **`service/`**: Business layer (`AccountService`, `AccountServiceImpl`) handling account creation and transactional persistence.
- **`web/`**: REST controller (`AccountRestController`) exposing `/api/bankAccounts` CRUD endpoints.

## Class Diagram

```mermaid
classDiagram
    class AccountType {
        <<enumeration>>
        CURRENT_ACCOUNT
        SAVING_ACCOUNT
    }

    class BankAccount {
        -String id
        -Date createAt
        -Double balance
        -String currency
        -AccountType type
    }

    class AccountProjection {
        <<interface>>
        +getId() String
        +getType() AccountType
        +getBalance() Double
    }

    class BankAccountRepository {
        <<interface>>
        +findByType(AccountType type) List~BankAccount~
    }

    class BankAccountRequestDTO {
        -Double balance
        -String currency
        -AccountType type
    }

    class BankAccountResponseDTO {
        -String id
        -Date createAt
        -Double balance
        -String currency
        -AccountType type
    }

    class AccountMapper {
        +fromBankAccount(BankAccount bankAccount) BankAccountResponseDTO
    }

    class AccountService {
        <<interface>>
        +addAccount(BankAccountRequestDTO bankAccountDTO) BankAccountResponseDTO
    }

    class AccountServiceImpl {
        -BankAccountRepository bankAccountRepository
        -AccountMapper accountMapper
        +addAccount(BankAccountRequestDTO bankAccountDTO) BankAccountResponseDTO
    }

    class AccountRestController {
        -BankAccountRepository bankAccountRepository
        -AccountService accountService
        -AccountMapper accountMapper
        +bankAccounts() List~BankAccount~
        +bankAccount(String id) BankAccount
        +save(BankAccountRequestDTO requestDTO) BankAccountResponseDTO
        +update(String id, BankAccount bankAccount) BankAccount
        +deleteAccount(String id) void
    }

    BankAccount --> AccountType : type
    BankAccountRequestDTO --> AccountType : type
    BankAccountResponseDTO --> AccountType : type
    AccountProjection ..> BankAccount : projects
    BankAccountRepository ..> BankAccount : manages
    AccountServiceImpl ..|> AccountService : implements
    AccountServiceImpl --> BankAccountRepository : uses
    AccountServiceImpl --> AccountMapper : uses
    AccountMapper ..> BankAccount : maps
    AccountMapper ..> BankAccountResponseDTO : returns
    AccountRestController --> BankAccountRepository : uses
    AccountRestController --> AccountService : uses
    AccountRestController --> AccountMapper : uses
```

## Configuration

Application settings are defined in `src/main/resources/application.yml`:
- Server port: `8081`
- H2 in-memory database: `jdbc:h2:mem:account-db`
- H2 web console enabled at `/h2-console`

On startup, `BankAccountServiceApplication` seeds 10 sample bank accounts with random balances and types in `MAD`.

## Running the Service

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

## Key Endpoints

- `GET /api/bankAccounts` — List all bank accounts
- `GET /api/bankAccounts/{id}` — Retrieve a single bank account by ID
- `POST /api/bankAccounts` — Create a new bank account
- `PUT /api/bankAccounts/{id}` — Update an existing bank account
- `DELETE /api/bankAccounts/{id}` — Delete a bank account
- `GET /bankAccounts?projection=p1` — Spring Data REST endpoint with projection `p1`
- `GET /bankAccounts/search/byType?t=CURRENT_ACCOUNT` — Filter accounts by type
