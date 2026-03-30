# Spring Data JPA Workshop for JDBC Engineers

Welcome! This guide is tailored for backend engineers transitioning from JDBC to Spring Data JPA / Hibernate.

## 1. How is this different from JDBC?

In JDBC, you manage connections manually (`Connection`, `PreparedStatement`, `ResultSet`), map columns to objects manually, and write native SQL strings for everything.

**With JPA / Hibernate:**
- **ORM (Object-Relational Mapping):** Tables are mapped to Java Objects (`@Entity`).
- **Data Repositories:** You create an interface extending `JpaRepository`. Spring *automatically* generates the implementation at runtime.
- **SQL Generation:** You rarely write SQL. Basic CRUD (`findById`, `save`) is built-in.
- **The "Hibernate Session":** Hibernate keeps track of persistent objects. If you modify a managed object within a `@Transactional` block, Hibernate automatically issues an `UPDATE` statement (Dirty Checking).

---

## 2. Best Practices Followed in this Project

1.  **Architecture (MVC Layers):**
    -   `Controller`: Handles HTTP requests, delegates work to the Service layer. Kept as thin as possible.
    -   `Service Interface` / `ServiceImpl`: Contains all business logic. We use Interfaces to heavily decouple our layers.
    -   `Repository`: Purely maps Java objects to Data operations.
2.  **Global Exception Handling (`@ControllerAdvice`):** Instead of `try-catch` blocks everywhere, we centrally intercept exceptions and map them to standard JSON formats (`404 Not Found`, `400 Bad Request`).
3.  **Validation:** We use `@Valid` in the controller and `@NotBlank` / `@Positive` in the DTO/Entity. This guarantees no junk data gets to the service layer.
4.  **Transaction Management (`@Transactional`):** Keeps methods atomic. If an update throws an exception halfway through, changes are rolled back automatically.

---

## 3. Database Initialization (H2)

We are using an in-memory database called H2.

### How does it reset/initialize automatically?
In `application.properties`, we configured:
-   `spring.jpa.hibernate.ddl-auto=create-drop`: On startup, Hibernate inspects your `Employee` entity and automatically runs `CREATE TABLE`. On shutdown, it drops it. 
-   `spring.jpa.defer-datasource-initialization=true`: This tells Spring to wait until Hibernate has created the schema, and *then* look for a `data.sql` file.
-   We placed our seed data in `src/main/resources/data.sql`. 

Because of `create-drop`, every time you stop and start the Spring Boot app, it resets perfectly to the state defined in `data.sql`!

*Trade-off Note: For production, you would never use `ddl-auto=create`. You would use a migration tool like Flyway or Liquibase, and set `ddl-auto=none` or `validate`.*

---

## 4. How Do I Run the App?

1.  Open terminal at `c:\Users\Admin\Desktop\java workspace\springData`.
2.  Run the Maven wrapper command to start Spring Boot:
    `mvn spring-boot:run`
    
    *(Alternatively, open the project in an IDE like IntelliJ / Eclipse and run `DemoApplication.main()`)*

3.  The app will sit at `http://localhost:8080`.

**H2 Console GUI**
You can view the raw database in your browser!
1.  Go to `http://localhost:8080/h2-console`
2.  Ensure JDBC URL is `jdbc:h2:mem:testdb`
3.  Username `sa`, Password [blank]
4.  Click Connect.

---

## 5. Endpoints & Postman Collection

Import the `Postman_Collection.json` file into Postman.

### Happy Cases Implemented:
1.  Get All Employees (`GET /api/employees`) - Spring `findAll()`
2.  Get By ID (`GET /api/employees/{id}`) - Spring `findById()`
3.  Create (`POST /api/employees`) - Spring `save()`
4.  Update (`PUT /api/employees/{id}`) - Fetches the entity, updates fields, `@Transactional` handles the flush.
5.  Search Custom (`GET /.../search?keyword=`) - Demonstrates custom JPQL `@Query`.
6.  Highest Paid (`GET ...`) - Demonstrates Native SQL mapping directly to Entity.

### Edge Cases Handled (Try the Errors folder in Postman):
1.  Searching for ID `999` returns `404 Not Found`. `ResourceNotFoundException`.
2.  Trying to create an Employee with an existing email returns `409 Conflict`.
3.  Trying to create an Employee with an invalid email format or negative salary returns `400 Bad Request` with exact field errors!
