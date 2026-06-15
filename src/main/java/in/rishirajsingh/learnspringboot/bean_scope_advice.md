In modern production applications, **Singleton scope is used about 90% to 95% of the time**, but it is definitely **not
enough** on its own.

The other scopes exist to solve specific architectural limitations of singletons when dealing with concurrent users,
HTTP state, and multithreading.

Here is a breakdown of how these scopes are used in modern real-world systems like Microservices and Single Page
Application (SPA) backends.

---

## 1. Why Singleton is Enough for 95% of Architecture

Modern backend frameworks (like Spring Boot, Node.js, and Go) are designed around **Stateless Architecture**.

Because services, repositories, and controllers do not store user-specific data in their instance variables, a single
instance can be shared globally across millions of concurrent requests safely.

```
Request 1 ----\
Request 2 ----+---> [ Shared Singleton OrderService ] ---> Database
Request 3 ----/      (Stateless: No instance variables changed)

```

Since the object never changes its internal state, it is completely thread-safe. This saves massive amounts of CPU and
memory garbage collection.

---

## 2. When Prototype Scope is Critical

Prototype scope is used when an object **must maintain internal state** and is **not thread-safe**. If multiple threads
access a stateful singleton simultaneously, they will overwrite each other's data (Data Corruption).

### Modern Real-World Examples:

* **Multithreaded Batch Processing:** If a bean processes a specific file chunk and keeps track of variables like
  `int currentLine` or `List<String> errorRecords`, it must be a **Prototype**. Each processing thread must get its own
  isolated worker bean.
* **Stateful Third-Party Libraries:** Legacy or specific cryptographic classes, token generators, and network socket
  connection wrappers that mutate state during a transaction cannot be shared safely across threads.

---

## 3. The Reality of Web-Aware Scopes (`Request`, `Session`)

The rise of modern Frontend architectures (React, Angular, Vue) and Stateless APIs has changed how Web Scopes are
utilized.

```
[ Traditional Architecture ]                      [ Modern Architecture ]
   Browser UI (Stateful Session)                     React App (Stateful UI Engine)
         |                                                 | (JWT / Auth Token)
         v                                                 v
  Spring Web MVC (Session Beans)                    Spring REST API (Stateless Singletons)

```

### Request Scope (Still Moderately Used)

* **Modern Use Case:** Used heavily for distributed tracing, logging, and metrics. For example, a Request-scoped bean
  captures an incoming HTTP request's `X-Correlation-ID` (a unique tracking token). Every service down the line reads
  from this bean to log the token, ensuring log tracing works correctly for that specific HTTP execution thread.

### Session Scope (Rarely Used in Modern APIs)

* **The Shift:** In modern apps, user state (like shopping carts or login sessions) is rarely stored in JVM server
  memory using `Session` scope.
* **Why?** If a microservice scales to 5 running instances, a user's session bean on Server A won't exist on Server B.
* **Modern Replacement:** Modern apps use **Stateless JWT tokens** passed via HTTP headers or offload the session data
  to external central caches like **Redis**.

---

## Summary Decision Matrix

| Scenario                                               | Best Scope Option       |
|--------------------------------------------------------|-------------------------|
| Core business logic, controllers, database DAOs        | **Singleton** (Default) |
| Multi-threaded processing tasks with internal counters | **Prototype**           |
| Tracking a unique user request trace/token across logs | **Request**             |
| Legacy server-side UI state tracking (monoliths)       | **Session**             |