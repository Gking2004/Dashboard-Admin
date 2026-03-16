# 🛡️ Dashboard Admin — RESTful User Management API

> **Backend API per la gestione degli utenti**, progettata con architettura a strati, DTO pattern e documentazione Swagger integrata.  
> Sviluppata con **Spring Boot 4**, **PostgreSQL** e **Java 25**.

---

## 📋 Panoramica

`dashboard_admin` è un'API REST per la gestione completa degli utenti in un sistema amministrativo.  
Il progetto adotta le best practice del mondo enterprise Java:

- **Architettura a strati** (Controller → Service → Repository)
- **DTO Pattern** per separare il contratto API dal modello interno
- **Global Exception Handling** con risposte di errore strutturate
- **Paginazione e sorting** su tutti gli endpoint di lista
- **Hashing delle password** con BCrypt
- **Documentazione API** automatica con OpenAPI / Swagger UI

---

## 🚀 Tecnologie utilizzate

| Tecnologia | Versione | Utilizzo |
|---|---|---|
| Java | 25 | Linguaggio principale |
| Spring Boot | 4.0.3 | Framework applicativo |
| Spring Data JPA | — | Accesso al database (ORM) |
| Spring Validation | — | Validazione degli input |
| PostgreSQL | — | Database principale |
| H2 (in-memory) | — | Database per i test |
| Lombok | 1.18.44 | Riduzione codice boilerplate |
| Springdoc OpenAPI | 2.8.5 | Documentazione Swagger UI |
| BCrypt | 0.10.2 | Hashing sicuro delle password |

---

## 🗂️ Struttura del progetto

```
src/main/java/.../dashboard_admin/
├── config/
│   ├── DataLoader.java        # Dati di seed al boot
│   └── SwaggerConfig.java     # Configurazione OpenAPI
├── controller/
│   └── UserController.java    # Endpoint REST
├── dto/
│   ├── mapper/
│   │   └── UserDTOMapper.java # Conversione Entity ↔ DTO
│   ├── request/
│   │   └── UserRequestDTO.java
│   └── response/
│       └── UserResponseDTO.java
├── entity/
│   ├── UserEntity.java        # Entità JPA principale
│   ├── Address.java
│   ├── Phone.java
│   └── Role.java              # Enum ruoli utente
├── exception/
│   ├── GlobalExceptionError.java      # Handler centralizato
│   ├── UserNotFoundException.java
│   ├── DuplicateEmailException.java
│   ├── DuplicateUsernameException.java
│   ├── InvalidPasswordException.java
│   └── ErrorResponse.java
├── repository/
│   └── UserRepository.java    # Spring Data JPA Repository
├── service/
│   └── UserService.java       # Business logic
└── util/
    └── PasswordHasher.java    # Utility BCrypt
```

---

## 📡 Endpoint API

| Metodo | Endpoint | Descrizione |
|---|---|---|
| `GET` | `/api/users` | Lista utenti paginata (con sorting) |
| `GET` | `/api/users/{id}` | Recupera utente per ID |
| `POST` | `/api/users` | Crea nuovo utente |
| `PUT` | `/api/users/{id}` | Aggiorna utente esistente |
| `DELETE` | `/api/users/{id}` | Elimina utente |
| `GET` | `/api/users/username/{username}` | Cerca per username |
| `GET` | `/api/users/email/{email}` | Cerca per email |
| `GET` | `/api/users/role/{role}` | Filtra per ruolo |
| `GET` | `/api/users/search?query=` | Ricerca testuale paginata |
| `GET` | `/api/users/exists/{id}` | Verifica esistenza utente |
| `GET` | `/api/users/count` | Conteggio totale utenti |
| `GET` | `/api/users/login` | Autenticazione utente |

📖 **Swagger UI** disponibile su: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## ⚙️ Configurazione e avvio

### Prerequisiti
- Java 25+
- Maven 3.9+
- PostgreSQL in esecuzione

### Configurazione database

Modifica `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/dashboard_admin
spring.datasource.username=<tuo_username>
spring.datasource.password=<tua_password>
spring.jpa.hibernate.ddl-auto=update
```

### Avvio

```bash
./mvnw spring-boot:run
```

---

## 🧪 Test

Il progetto include test con database **H2 in-memory** per isolamento dall'ambiente di produzione.

```bash
./mvnw test
```

---

## 🏗️ Scelte architetturali

- **DTO Pattern**: `UserRequestDTO` e `UserResponseDTO` disaccoppiano il contratto HTTP dall'entità JPA, proteggendo i campi sensibili (es. password) dalle risposte API.
- **Global Exception Handler**: `GlobalExceptionError` centralizza la gestione degli errori restituendo sempre un `ErrorResponse` strutturato e consistente.
- **Paginazione**: tutti gli endpoint di lista supportano `page`, `size` e `sort` tramite `Pageable` di Spring Data.
- **Audit automatico**: `@PrePersist` e `@PreUpdate` su `UserEntity` aggiornano automaticamente `createdAt` e `updatedAt`.

---

## 👨‍💻 Autore

**Giuseppe Tesse**  
Studente di Informatica — Progetto scolastico di secondo anno
