package in.rishirajsingh.learnspringboot.impl;

import in.rishirajsingh.learnspringboot.NotificationService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class EmailNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("email sending... " + message);
    }
}
