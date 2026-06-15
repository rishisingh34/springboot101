package in.rishirajsingh.learnspringboot;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

/**
 * APPROACH 1: Automatic Bean Detection
 * * Note on execution: Even though @Component is declared here, your explicit @Bean
 * configuration in AppConfig.java overrides it. However, Spring still respects and
 * executes the @PostConstruct and @PreDestroy lifecycle annotations defined on this class
 * for the constructed instance.
 */
@Component
public class PaymentService {
    private final String createdBy;

    // Used by @Component scanning
    public PaymentService() {
        this.createdBy = "Component Scanner (@Component)";
    }

    // Used by manual @Bean configuration
    public PaymentService(String createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * LIFECYCLE PHASE: Initialization
     * * @PostConstruct tells Spring to execute this method immediately AFTER the bean
     * instance is created, its constructor completes, and all dependencies are injected.
     * * Log context: This is why "before paying..." is printed in the console
     * while the ApplicationContext is still initializing, right before Tomcat fully starts.
     */
    @PostConstruct
    public void afterInit() {
        System.out.println("before paying...");
    }

    /**
     * LIFECYCLE PHASE: Destruction
     * * @PreDestroy tells Spring to execute this method immediately BEFORE the bean
     * is destroyed and removed from the container cache (e.g., when the application shuts down).
     * * Log context: This triggers when the [ionShutdownHook] starts a Graceful Shutdown,
     * printing "after payment is done" right before the process exits with code 130 (SIGINT / Stopped by user).
     */
    @PreDestroy
    public void beforeDestroy() {
        System.out.println("after payment is done");
    }

    /**
     * CORE BUSINESS LOGIC METHOD
     * Triggered explicitly by your CommandLineRunner after the context has completely started.
     */
    public void pay() {
        System.out.println("paying... (Bean created by: " + createdBy + ")");
    }
}