# Spring Boot Bean Management Demo

This project demonstrates how the Spring Inversion of Control (IoC) Container discovers, instantiates, and manages Beans
using automatic configuration versus explicit Java configuration.

---

## What is a Spring Bean?

A **Bean** is simply an object that is instantiated, assembled, and managed by the Spring IoC Container instead of being
manually created and managed by your application lifecycle.

### How the IoC Container Manages Beans

```
[ Classes / Configs ] ---> ( Scanned by IoC Container ) ---> [ ApplicationContext ] ---> ( Managed Lifecycle )

```

1. **Registry:** Spring scans the classpath for metadata annotations or configurations.
2. **Instantiation:** The container instantiates the objects.
3. **Storage:** Objects are stored inside the `ApplicationContext` cache (typically as singletons).
4. **Lifecycle Execution:** Spring triggers lifecycle phases (like running `CommandLineRunner`).

---

## Configuration Approaches

This repository implements two competing ways to define the same `PaymentService` bean:

### 1. Automatic Bean Detection (`@Component`)

* **File:** `PaymentService.java`
* **Mechanism:** Spring implicitly detects the class via component scanning and registers it automatically using the
  class name as the bean ID (`paymentService`).

### 2. Explicit Manual Definition (`@Configuration` + `@Bean`)

* **File:** `AppConfig.java`
* **Mechanism:** Spring runs the explicit method annotated with `@Bean`. The method name becomes the bean ID (
  `paymentService`).

---

## Behavior: Bean Overriding Resolution

When both approaches define a bean with the identical ID (`paymentService`), Spring resolves the conflict based on
configuration priority:

* **Behavior:** Explicit configuration (`@Bean`) takes precedence over automatic component scanning (`@Component`).
* **Verification:** The console output confirms that the version instantiated inside `AppConfig.java` is the active bean
  injected into the execution layer.