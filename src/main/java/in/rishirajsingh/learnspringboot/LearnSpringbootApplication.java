package in.rishirajsingh.learnspringboot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnSpringbootApplication implements CommandLineRunner {

    PaymentService paymentService;

    LearnSpringbootApplication(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public static void main(String[] args) {
        SpringApplication.run(LearnSpringbootApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        paymentService.pay();
    }
}