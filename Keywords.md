# 📘 Java + Spring Boot + Swagger + Lombok Cheatsheet

## ☕ Основные ключевые слова Java

### class
Определяет класс (описание объекта).
```java
public class User {
    private String name;
}
```

### interface
Контракт: определяет методы без реализации.
```java
public interface Animal {
    void sound();
}
```

### extends
Наследование от класса.
```java
public class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Woof!");
    }
}
```

### implements
Реализация интерфейса.
```java
public class Cat implements Animal {
    @Override
    public void sound() {
        System.out.println("Meow!");
    }
}
```

### final
- Переменная → нельзя изменить.  
- Метод → нельзя переопределить.  
- Класс → нельзя наследовать.
```java
final int age = 18;
```

### static
Принадлежит классу, а не объекту.
```java
public class MathUtil {
    public static int sum(int a, int b) {
        return a + b;
    }
}
```

### this
Ссылка на текущий объект.
```java
public class User {
    private String name;
    public User(String name) {
        this.name = name; // this.name → поле класса
    }
}
```

### super
Обращение к родительскому классу.
```java
class Animal {
    void eat() { System.out.println("Eating"); }
}

class Dog extends Animal {
    void eat() {
        super.eat(); // вызов метода родителя
        System.out.println("Dog eating");
    }
}
```

### new
Создание объекта.
```java
User user = new User("Alex");
```

### void
Метод ничего не возвращает.
```java
public void sayHello() {
    System.out.println("Hello!");
}
```

### public / private / protected
Уровни доступа:
- public — видно всем.
- private — видно только в классе.
- protected — видно в классе и наследниках.

### package и import
Организация кода.
```java
package com.example.todo;
import java.util.List;
```

---

## 🌱 Основные аннотации Spring Boot

### @SpringBootApplication
Главный класс приложения.
```java
@SpringBootApplication
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}
```

### @RestController
Обозначает класс как контроллер для REST API.
```java
@RestController
public class UserController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello!";
    }
}
```

### @GetMapping / @PostMapping
Определяют маршруты для GET и POST запросов.
```java
@GetMapping("/users")
public List<User> getUsers() { return repo.findAll(); }

@PostMapping("/users")
public User create(@RequestBody User user) { return repo.save(user); }
```

### @RequestBody
Берёт данные из тела запроса.
```java
@PostMapping("/users")
public User create(@RequestBody User user) {
    return repo.save(user);
}
```

### @PathVariable
Берёт параметр из URL.
```java
@GetMapping("/users/{id}")
public User getById(@PathVariable Long id) {
    return repo.findById(id).orElseThrow();
}
```

### @RequestParam
Берёт параметр из строки запроса (?name=...).
```java
@GetMapping("/search")
public List<User> search(@RequestParam String name) {
    return repo.findByName(name);
}
```

### @Service
Класс с бизнес-логикой.
```java
@Service
public class UserService { ... }
```

### @Repository
Работа с базой данных.
```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> {}
```

### @Entity
Класс-сущность (таблица в БД).
```java
@Entity
public class User {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
}
```

### @Autowired
Автоматическая подстановка зависимостей (инъекция).
```java
@Service
public class UserService {
    @Autowired
    private UserRepository repo;
}
```

### @Component
Общий управляемый Spring бин.

### @Configuration и @Bean
Ручная настройка бинов.
```java
@Configuration
public class AppConfig {
    @Bean
    public PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }
}
```

---

## 📖 Swagger (OpenAPI)

### @Tag
Группировка эндпоинтов.
```java
@RestController
@Tag(name = "User API")
public class UserController { ... }
```

### @Operation
Описание эндпоинта.
```java
@Operation(summary = "Создать пользователя", description = "Возвращает созданного User")
@PostMapping("/users")
public User create(@RequestBody User user) { ... }
```

### @Parameter
Описание параметров запроса.
```java
@GetMapping("/users/{id}")
@Operation(summary = "Найти по ID")
public User getById(@Parameter(description = "ID пользователя") @PathVariable Long id) { ... }
```

---

## 🍀 Lombok

### @Getter и @Setter
Автоматически генерируют геттеры/сеттеры.
```java
@Getter @Setter
public class UserDto {
    private String name;
}
```

### @Data
Создаёт геттеры, сеттеры, equals, hashCode, toString.
```java
@Data
public class User {
    private String name;
    private int age;
}
```

### @Builder
Строитель для удобного создания объектов.
```java
@Builder
public class User {
    private String name;
    private int age;
}

User u = User.builder().name("Alex").age(25).build();
```

### @NoArgsConstructor / @AllArgsConstructor
Генерируют конструкторы (пустой и со всеми полями).
```java
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String name;
    private int age;
}
```