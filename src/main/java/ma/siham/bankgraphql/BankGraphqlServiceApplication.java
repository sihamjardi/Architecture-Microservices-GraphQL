package ma.siham.bankgraphql;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale Spring Boot
 * Lance l'application GraphQL
 */
@SpringBootApplication
public class BankGraphqlServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankGraphqlServiceApplication.class, args);
    }
}
