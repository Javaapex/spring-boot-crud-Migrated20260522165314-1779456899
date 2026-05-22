# Test Plan: Spring Boot CRUD — Java 17 Migration

---

## 1. Unit Test Inventory

### 1.1 `ResponseStructure<T>`

| Method | Assertions |
|---|---|
| `setStatusCode(int)` / `getStatusCode()` | Returns exact value set; default is `0` |
| `setMessage(String)` / `getMessage()` | Returns exact string; handles `null` without NPE |
| `setData(T)` / `getData()` | Returns correct typed object; supports `String`, `Student`, `List<Student>` |
| Generic type safety | `ResponseStructure<Student>` does not accept raw incompatible types at compile time |
| Null data | `getData()` returns `null` when never set |

```java
// Example JUnit 5 skeleton
class ResponseStructureTest {

    @Test
    void testStatusCodeGetterSetter() {
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(200);
        assertEquals(200, rs.getStatusCode());
    }

    @Test
    void testNullMessageDoesNotThrow() {
        ResponseStructure<String> rs = new ResponseStructure<>();
        assertDoesNotThrow(() -> rs.setMessage(null));
        assertNull(rs.getMessage());
    }

    @Test
    void testGenericDataWithStudentType() {
        ResponseStructure<Student> rs = new ResponseStructure<>();
        Student s = new Student();
        s.setId(1);
        rs.setData(s);
        assertEquals(1, rs.getData().getId());
    }
}
```

---

### 1.2 `Student`

| Method | Assertions |
|---|---|
| `setId(int)` / `getId()` | Returns exact int value |
| `setName(String)` / `getName()` | Returns exact string; handles `null` |
| `setEmail(String)` / `getEmail()` | Returns exact string; handles `null` and empty string |
| `@Entity` annotation present | Verified via reflection |
| `@Id` + `@GeneratedValue` on `id` field | Verified via reflection |
| `jakarta.persistence` imports | Compile-time check — no `javax.persistence` references |

```java
class StudentTest {

    @Test
    void testFieldGettersAndSetters() {
        Student student = new Student();
        student.setId(42);
        student.setName("Alice");
        student.setEmail("alice@example.com");

        assertEquals(42, student.getId());
        assertEquals("Alice", student.getName());
        assertEquals("alice@example.com", student.getEmail());
    }

    @Test
    void testEntityAnnotationPresent() {
        assertTrue(Student.class.isAnnotationPresent(
            jakarta.persistence.Entity.class));
    }

    @Test
    void testIdAnnotationOnIdField() throws NoSuchFieldException {
        var field = Student.class.getDeclaredField("id");
        assertTrue(field.isAnnotationPresent(jakarta.persistence.Id.class));
        assertTrue(field.isAnnotationPresent(
            jakarta.persistence.GeneratedValue.class));
    }
}
```

---

### 1.3 `SpringBootCrudApplication`

| Check | Assertion |
|---|---|
| Application context loads | `@SpringBootTest` context starts without exceptions |
| `@SpringBootApplication` present | Annotation exists on main class |
| `main()` does not throw | Invocation completes without exception in test profile |

```java
@SpringBootTest
class SpringBootCrudApplicationTest {

    @Test
    void contextLoads() {
        // passes if context starts successfully
    }
}
```

---

## 2. Automated Test Plan

### 2.1 Integration Tests (Spring Boot Test Slice)

| Test ID | Scope | Scenario | Expected Result |
|---|---|---|---|
| IT-01 | Repository | Save `Student` entity and retrieve by ID | Persisted entity matches input fields |
| IT-02 | Repository | Save duplicate email (if constrained) | Exception or controlled error response |
| IT-03 | Repository | Delete student by ID | Entity no longer found in DB |
| IT-04 | Repository | Find all students on empty DB | Returns empty list, no exception |
| IT-05 | Context | Full Spring context startup | No bean wiring errors, no missing dependencies |

```java
@DataJpaTest
class StudentRepositoryIntegrationTest {

    @Autowired
    private StudentRepository studentRepository; // assumed to exist

    @Test
    void testSaveAndFindById() {
        Student s = new Student();
        s.setName("Bob");
        s.setEmail("bob@test.com");
        Student saved = studentRepository.save(s);
        Optional<Student> found = studentRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Bob", found.get().getName());
    }
}
```

---

### 2.2 API / Controller Tests (if REST layer exists)

> ⚠️ No controller code was provided. These tests should be added once controller classes are available.

| Test ID | Endpoint | Method | Scenario | Expected HTTP Status | Expected Body |
|---|---|---|---|---|---|
| API-01 | `/students` | `POST` | Create valid student | `201 Created` | `ResponseStructure` with student data |
| API-02 | `/students/{id}` | `GET` | Fetch existing student | `200 OK` | Student JSON payload |
| API-03 | `/students/{id}` | `GET` | Fetch non-existent ID | `404 Not Found` | Error message in `ResponseStructure` |
| API-04 | `/students/{id}` | `PUT` | Update student fields | `200 OK` | Updated student in response |
| API-05 | `/students/{id}` | `DELETE` | Delete existing student | `200 OK` or `204 No Content` | Success message |
| API-06 | `/students` | `POST` | Missing required fields | `400 Bad Request` | Validation