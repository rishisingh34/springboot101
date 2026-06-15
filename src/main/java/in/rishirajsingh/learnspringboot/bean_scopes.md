# Spring Bean Scopes Guide

## 1. Core Standalone Scopes

These two scopes are available in any Spring application (Console, Desktop, or Web).

### A. Singleton Scope (Default)

Only one instance of the bean is created per Spring IoC container. This single instance is cached in memory, and every
request for that bean identifier returns the exact same object reference.

* **Characteristics:** Stateless beans, thread-safe services, read-only components.
* **Lifecycle:** Instantiated during application startup; destroyed when the context shuts down.

### B. Prototype Scope

A new bean instance is created every single time it is requested from the container (via injection or explicit lookup).

* **Characteristics:** Stateful beans, non-thread-safe components.
* **Lifecycle:** Spring instantiates and initializes the bean, but **does not track its complete lifecycle**. The
  container hands it over to the client, and the client is responsible for resource cleanup. Therefore, `@PreDestroy`
  hooks are **not** called on prototype beans.

---

## 2. Web-Aware Scopes

These scopes are only available in a web-aware `ApplicationContext` (e.g., Spring MVC / Spring Boot Web).

| Scope           | Visibility Lifecycle                                                                                | Primary Use Case                                       |
|-----------------|-----------------------------------------------------------------------------------------------------|--------------------------------------------------------|
| **Request**     | A single instance per HTTP request. Created at request start, destroyed at request completion.      | Storing request-specific metadata, user IP audits.     |
| **Session**     | A single instance per HTTP Session lifecycle. Shared across multiple requests from the same client. | User authentication state, shopping carts.             |
| **Application** | A single instance per `ServletContext` lifecycle. Shared globally across the web application.       | Application-wide configuration counters or themes.     |
| **WebSocket**   | A single instance per active WebSocket session lifecycle.                                           | Real-time chat configurations, user connection states. |

---

## 3. Code Implementation Examples

### Defining Scopes via Stereotype Annotations (`@Component`)

To specify a scope using classpath scanning, use the `@Scope` annotation alongside `@Component`:

```java
package in.rishirajsingh.learnspringboot.scope;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
// ConfigurableBeanFactory.SCOPE_SINGLETON is identical to "singleton"
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
public class SingletonService {
    public void execute() {
        System.out.println("Singleton instance hash: " + this.hashCode());
    }
}

```

```java
package in.rishirajsingh.learnspringboot.scope;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
// ConfigurableBeanFactory.SCOPE_PROTOTYPE is identical to "prototype"
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class PrototypeService {
    public void execute() {
        System.out.println("Prototype instance hash: " + this.hashCode());
    }
}

```

### Defining Scopes via Java Configuration (`@Configuration` + `@Bean`)

When using explicit manual declaration, apply the `@Scope` annotation directly to the factory method:

```java
package in.rishirajsingh.learnspringboot.scope;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.web.context.WebApplicationContext;

@Configuration
public class ScopeConfig {

    @Bean
    @Scope(WebApplicationContext.SCOPE_REQUEST) // "request" scope
    public UserTracker requestScopedTracker() {
        return new UserTracker();
    }

    @Bean
    @Scope(WebApplicationContext.SCOPE_SESSION) // "session" scope
    public ShoppingCart sessionScopedCart() {
        return new ShoppingCart();
    }
}

```

---

## 5. Architectural Trap: Singleton-Prototype Injection Problem

When a Prototype-scoped bean is injected into a Singleton-scoped bean, a major lifecycle conflict occurs:

Because the Singleton bean is instantiated only once during startup, its dependencies are also injected **only once**.
Consequently, the Singleton bean will permanently hold onto the exact same instance of the Prototype bean, destroying
its intended prototype behavior.

### Resolution: Using ObjectFactory or Provider

To ensure a fresh instance of the Prototype bean is retrieved dynamically upon each execution inside the Singleton, use
`ObjectFactory<T>`:

```java
package in.rishirajsingh.learnspringboot.scope;

import org.springframework.beans.factory.ObjectFactory;
import org.springframework.stereotype.Component;

@Component
public class SingletonManager {

    // ObjectFactory defers bean resolution until thegetObject() method is explicitly called
    private final ObjectFactory<PrototypeService> prototypeFactory;

    public SingletonManager(ObjectFactory<PrototypeService> prototypeFactory) {
        this.prototypeFactory = prototypeFactory;
    }

    public void processTask() {
        // Generates a brand new instance of PrototypeService every time this method executes
        PrototypeService freshPrototype = prototypeFactory.getObject();
        freshPrototype.execute();
    }
}

```