# Dependency Injection Types, Comparisons, and Implementations

## 1. Types of Dependency Injection?

Spring allows dependencies to be supplied to a bean using three distinct mechanisms:

1. **Constructor Injection** (Recommended for most scenarios)
2. **Setter Injection** (Used for optional or mutable dependencies)
3. **Field Injection** (Discouraged in modern production development)

---

## 2. Code Implementation Examples

### Interface Definition

All examples utilize the following common interface contract:

```java
package in.rishirajsingh.learnspringboot;

public interface NotificationService {
    void send(String message);
}

```

### A. Constructor Injection

Dependencies are provided through the class constructor during object instantiation.

```java
package in.rishirajsingh.learnspringboot.di;

import in.rishirajsingh.learnspringboot.NotificationService;
import org.springframework.stereotype.Component;

@Component
public class ConstructorInjectedController {

    // Final ensures the dependency immutable (cannot be changed after initialization)
    private final NotificationService notificationService;

    // As of Spring 4.x+, @Autowired is optional if the class has only one constructor
    public ConstructorInjectedController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void execute() {
        notificationService.send("Via Constructor Injection");
    }
}

```

### B. Setter Injection

The container initializes the object with a default no-argument constructor and subsequently invokes setter methods to
inject the dependencies.

```java
package in.rishirajsingh.learnspringboot.di;

import in.rishirajsingh.learnspringboot.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SetterInjectedController {

    // Cannot be final; must allow modification via the setter method post-instantiation
    private NotificationService notificationService;

    @Autowired
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void execute() {
        notificationService.send("Via Setter Injection");
    }
}

```

### C. Field Injection

Dependencies are injected directly into private fields using Java Reflection, bypassing constructors and setter methods
entirely.

```java
package in.rishirajsingh.learnspringboot.di;

import in.rishirajsingh.learnspringboot.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FieldInjectedController {

    @Autowired // Uses reflection to forcefully assign the private field variable
    private NotificationService notificationService;

    public void execute() {
        notificationService.send("Via Field Injection");
    }
}

```

---

## 3. Structural and Mechanical Comparison

| Feature                 | Constructor Injection                                                  | Setter Injection                                                       | Field Injection                                                              |
|-------------------------|------------------------------------------------------------------------|------------------------------------------------------------------------|------------------------------------------------------------------------------|
| **Object Immutability** | **Supported.** Fields can be declared `final`.                         | **Not Supported.** Fields cannot be `final`.                           | **Not Supported.** Fields cannot be `final`.                                 |
| **Null Safety**         | **High.** Object cannot be instantiated without its dependencies.      | **Low.** Object can exist in a partially initialized state.            | **Low.** Throws a `NullPointerException` if instantiated outside Spring.     |
| **Testing Ease**        | **High.** Can pass mock objects directly into the constructor.         | **Medium.** Requires calling setter methods in testing code.           | **Low.** Requires heavy reflection tools (Mockito) to inject mocks.          |
| **Spring Coupling**     | **None.** The class remains pure Java and can function without Spring. | **None.** The class remains pure Java and can function without Spring. | **High.** Completely dependent on the Spring container to initialize fields. |

---

## 4. Architectural Pros and Cons

### Constructor Injection

* **Pros:** Guarantees that the bean is fully initialized and valid before execution begins; supports immutability via
  `final`; simplifies unit testing without framework overhead.
* **Cons:** Can complicate configuration patterns if a class accumulates too many dependencies (which is often a sign of
  poor single-responsibility design).

### Setter Injection

* **Pros:** Highly flexible; allows dependencies to be changed, swapped, or reconfigured dynamically at runtime; ideal
  for optional dependencies that can fall back to defaults.
* **Cons:** Vulnerable to runtime errors; components can accidentally execute before setter methods are completely run
  by the container, leading to uninitialized states.

### Field Injection

* **Pros:** Highly concise; reduces boilerplate setup code.
* **Cons:** Violates encapsulation by altering private fields via reflection; hides architectural flaws because adding a
  new dependency takes only one line, making classes unsustainably large without notice; prevents the class from being
  instantiated safely in standard vanilla Java unit tests.