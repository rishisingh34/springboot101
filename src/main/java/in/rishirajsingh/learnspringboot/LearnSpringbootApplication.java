package in.rishirajsingh.learnspringboot;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnSpringbootApplication implements CommandLineRunner {

    private final NotificationService smsNotificationService;
    private final NotificationService emailNotificationService;

    /**
     * ============================================================================
     * SPRING DEPENDENCY RESOLUTION RULES (THE ALGORITHM)
     * ============================================================================
     * When Spring sees a parameter requiring an Interface (NotificationService),
     * it follows a strict 3-step decision tree to resolve ambiguities:
     * <p>
     * STEP 1: Strict Matching via @Qualifier
     * --------------------------------------
     * If a parameter has a @Qualifier annotation, Spring bypasses all other rules
     * and looks for a bean with that exact customized qualifier name.
     * -> Result for parameter 1: Matches the bean explicitly marked @Qualifier("SmsNotif").
     * <p>
     * STEP 2: Tie-Breaking via @Primary (Fallback 1)
     * -----------------------------------------------
     * If no @Qualifier is present, Spring checks if one of the competing beans
     * is marked with the @Primary annotation. If found, it uses that one.
     * -> Result for parameter 2: If EmailNotificationService is marked @Primary,
     * it will be chosen here.
     * <p>
     * STEP 3: Resolution via Parameter Variable Name (Fallback 2)
     * -------------------------------------------------------------
     * If there is no @Qualifier AND no @Primary bean exists, Spring falls back to
     * "Bean Name Matching". It looks at the variable name of your parameter
     * and matches it against default bean IDs (camelCase class names).
     * -> Result for parameter 2: Because the parameter is named 'emailNotificationService',
     * Spring will successfully match it to the EmailNotificationService bean ID.
     * <p>
     * CRITICAL FAILURE: If none of these rules yield a single match, Spring stops
     * and throws a NoUniqueBeanDefinitionException, failing your app startup.
     */
    public LearnSpringbootApplication(
            @Qualifier("SmsNotif") NotificationService smsNotificationService,
            NotificationService emailNotificationService
    ) {
        this.smsNotificationService = smsNotificationService;
        this.emailNotificationService = emailNotificationService;
    }

    public static void main(String[] args) {
        SpringApplication.run(LearnSpringbootApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        smsNotificationService.send("Hello there!");
        emailNotificationService.send("Hola, amigo!");
    }
}