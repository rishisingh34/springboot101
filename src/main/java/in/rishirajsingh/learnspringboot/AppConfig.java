package in.rishirajsingh.learnspringboot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * APPROACH 2: Explicit Manual Bean Definition
 * * @Configuration tells the Spring IoC Container that this class contains
 * bean definitions and application configurations.
 * Under the hood, Spring wraps this class in a CGLIB proxy to guarantee
 * that @Bean methods return a shared singleton instance.
 */
@Configuration
public class AppConfig {

    /**
     * @Bean tells Spring: "Run this method, grab the returned object,
     * and register it as a bean inside the application context."
     * By default, the bean's ID/name will be the method name: "paymentService"
     */
    @Bean
    public PaymentService paymentService() {
        return new PaymentService("Explicit Configuration (@Bean)");
    }
}

/* ============================================================================
 * SPRING BEAN CREATION SUMMARY NOTES
 * ============================================================================
 *
 * HOW TO CREATE BEANS?
 * * 1. Using @Component (and stereotype annotations) -> AUTOMATIC & IMPLICIT
 * - @Component      // Generic stereotype for any Spring-managed component.
 * - @Service        // Refines @Component for Business Logic layer.
 * - @Repository     // Refines @Component for Data Access Layer (handles DB exceptions).
 * - @Controller     // Web Layer: Used for traditional Spring MVC.
 * //   - Methods return a View Name (String) matching an HTML/JSP page.
 * //   - Relies on a ViewResolver to compile and render UI templates.
 * //   - Requires @ResponseBody on methods to return raw data.
 * - @RestController // Web Layer: Tailored specifically for RESTful Web Services APIs.
 * //   - Combination of @Controller and @ResponseBody.
 * //   - Methods return Data (Objects, Lists) directly serialized
 * //     into the HTTP response body (JSON/XML).
 * //   - Bypasses the ViewResolver completely (ideal for SPAs/Mobile).
 *
 * 2. Using @Bean inside a @Configuration class -> MANUAL & EXPLICIT
 * - You write the instantiation logic (`new MyClass()`) explicitly inside a method.
 *
 * ============================================================================
 * DIFFERENCE BETWEEN @Component VS @Configuration + @Bean
 * ============================================================================
 * * +------------------------+---------------------------+----------------------------+
 * | FEATURE                | @Component (Stereotypes)  | @Bean (+ @Configuration)   |
 * +------------------------+---------------------------+----------------------------+
 * | Target Placement       | Class-level annotation.   | Method-level annotation.   |
 * +------------------------+---------------------------+----------------------------+
 * | Discovery              | Found implicitly via      | Declared explicitly in a   |
 * |                        | Component Scanning.       | Java configuration class.  |
 * +------------------------+---------------------------+----------------------------+
 * | Source Code Ownership  | REQUIRED. You must own    | NOT REQUIRED. Can be used  |
 * |                        | the source code to place  | to turn third-party classes|
 * |                        | the annotation on it.     | (JARs) into beans.         |
 * +------------------------+---------------------------+----------------------------+
 * | Custom Initialization  | Limited. Relies mostly    | Highly flexible. You can   |
 * | Logic                  | on default constructors  | write complex custom setup |
 * |                        | and @PostConstruct.       | logic before returning it. |
 * +------------------------+---------------------------+----------------------------+
 * * ============================================================================
 * WHEN TO USE WHICH? (Rule of Thumb)
 * ============================================================================
 * * USE @Component (or @Service/@Repository/@RestController) WHEN:
 * - You are writing your own application classes from scratch (e.g., your own
 * business services, controllers, or database repositories).
 * * USE @Configuration + @Bean WHEN:
 * - You need to register an instance of a class from an external library
 * that you didn't write (e.g., AmazonSDK Client, Retrofit, ModelMapper).
 * - You need to conditionally create beans based on environment properties.
 * - You need multiple beans of the EXACT SAME CLASS but configured
 * with different initial values (e.g., configuring two distinct DataSource beans).
 * * ============================================================================
 */