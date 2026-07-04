package sn.ia.gestion_assurance;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import sn.ia.gestion_assurance.entity.Zone;
import sn.ia.gestion_assurance.repository.ZoneRepository;

@SpringBootApplication
public class GestionAssuranceApplication {

	public static void main(String[] args) {

		SpringApplication.run(GestionAssuranceApplication.class, args);

	}

	// Insère quelques zones d'exemple au démarrage si la table est vide
	@Bean
	public CommandLineRunner initZones(ZoneRepository zoneRepository) {
		return args -> {
			if (zoneRepository.count() == 0) {
				zoneRepository.save(new Zone(null, -17.4676, 14.7167));  // Dakar
				zoneRepository.save(new Zone(null, -16.9359, 14.7910));  // Thiès
				zoneRepository.save(new Zone(null, -16.4897, 16.0179));  // Saint-Louis
				zoneRepository.save(new Zone(null, -15.5511, 12.5556));  // Ziguinchor
				zoneRepository.save(new Zone(null, -15.1132, 14.6161));  // Kaolack
			}
		};
	}
}
