package ma.tp18.grpc;

import ma.tp18.grpc.entities.Compte;
import ma.tp18.grpc.entities.TypeCompte;
import ma.tp18.grpc.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class GrpcApplication {
    public static void main(String[] args) {
        SpringApplication.run(GrpcApplication.class, args);
    }

    @Bean
    CommandLineRunner init(CompteRepository repo) {
        return args -> {
            repo.save(new Compte(null, 1500, new Date(), TypeCompte.COURANT));
            repo.save(new Compte(null, 8200, new Date(), TypeCompte.EPARGNE));
            repo.save(new Compte(null, 430, new Date(), TypeCompte.COURANT));
        };
    }
}
