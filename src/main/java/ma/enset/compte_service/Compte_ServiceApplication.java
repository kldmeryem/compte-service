package ma.enset.compte_service;

import ma.enset.compte_service.entities.Compte;
import ma.enset.compte_service.entities.TypeCompte;
import ma.enset.compte_service.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;

@SpringBootApplication
public class Compte_ServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Compte_ServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(CompteRepository compteRepository) {
		return args -> {
			for (int i = 0; i < 3; i++) {
				Compte compte = Compte.builder()
						.id(UUID.randomUUID().toString())
						.solde(1000 + Math.random() * 9000)
						.dateCreation(new Date())
						.type(Math.random() > 0.5 ? TypeCompte.COURANT : TypeCompte.EPARGNE)
						.build();
				compteRepository.save(compte);
			}

			compteRepository.findAll().forEach(c -> {
				System.out.println("**********************");
				System.out.println(c.getId());
				System.out.println(c.getSolde());
				System.out.println(c.getDateCreation());
				System.out.println(c.getType());
			});
		};
	}
}