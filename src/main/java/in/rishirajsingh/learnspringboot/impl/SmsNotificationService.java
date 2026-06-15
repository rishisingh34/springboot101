package in.rishirajsingh.learnspringboot.impl;

import in.rishirajsingh.learnspringboot.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@Qualifier("SmsNotif")
@ConditionalOnProperty(name = "notification.type", havingValue = "sms")
public class SmsNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("Sms sending... " + message);
    }
}

/**
 * APPROACH 1: Automatic Bean Detection with Conditional Registration
 * * ============================================================================
 * WHAT IS @ConditionalOnProperty?
 * ============================================================================
 *
 * @ConditionalOnProperty is a specialized Spring Boot condition annotation used
 * for "Conditional Bean Registration". It acts as a logical IF-statement for the
 * Spring IoC container during the application startup phase.
 * <p>
 * Instead of unconditionally turning this class into a bean, Spring checks the
 * application configuration files (like application.properties or application.yml)
 * to verify if a specific configuration key matches a specific expected value.
 * <p>
 * ============================================================================
 * PARAMETER BREAKDOWN
 * ============================================================================
 * 1. name = "notifaction.type"
 * - Specifies the exact configuration key Spring must look up in the properties file.
 * - (Note: Watch out for the typo in "notifaction.type" vs "notification.type").
 * * 2. havingValue = "sms"
 * - Specifies the exact target value required to trigger registration.
 * - This bean will ONLY be created if the configuration file explicitly declares:
 * notifaction.type=sms
 * <p>
 * ============================================================================
 * THE MECHANICAL OUTCOME
 * ============================================================================
 * Scenario A: The property matches (notifaction.type=sms)
 * - Spring instantiates this class, registers it as a bean, and applies the
 * @Qualifier("SmsNotif") tag to it. It becomes available for injection.
 * * Scenario B: The property mismatches or is missing (e.g., notifaction.type=email)
 * - Spring completely IGNORES this class during component scanning.
 * - No bean is created in the container memory.
 * - If another class strictly demands @Qualifier("SmsNotif") while this is disabled,
 * the application will throw a NoSuchBeanDefinitionException and crash on startup.
 */