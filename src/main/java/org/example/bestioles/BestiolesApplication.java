package org.example.bestioles;

import org.example.bestioles.Repository.AnimalRepository;
import org.example.bestioles.Repository.PersonRepository;
import org.example.bestioles.Repository.RoleRepository;
import org.example.bestioles.Repository.SpeciesRepository;
import org.example.bestioles.model.Species;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
public class BestiolesApplication implements CommandLineRunner {

    private final SpeciesRepository speciesRepository;
    private final AnimalRepository animalRepository;
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;

    public BestiolesApplication(
            SpeciesRepository speciesRepository,
            AnimalRepository animalRepository,
            PersonRepository personRepository,
            RoleRepository roleRepository
    ) {
        this.speciesRepository = speciesRepository;
        this.animalRepository = animalRepository;
        this.personRepository = personRepository;
        this.roleRepository = roleRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(BestiolesApplication.class, args);
    }

    @Override
    @Transactional
    public void run(String... args) {

        System.out.println("\n--- Génération de 5 personnes aléatoires ---");
        personRepository.generateRandomPersons(5);

        System.out.println("\n--- Personnes présentes après génération ---");
        personRepository.findAll()
                .forEach(p -> System.out.println(p.getFirstname() + " " + p.getLastname()));

        System.out.println("=== Application Bestioles démarrée ===");

        System.out.println("\n--- Test findFirstByCommonName(\"Chat\") ---");
        Species sp1 = speciesRepository.findFirstByCommonName("Chat");
        System.out.println(sp1 != null ? sp1.getCommonName() + " - " + sp1.getLatinName() : "Aucun résultat");

        System.out.println("\n--- Test findByLatinNameContainingIgnoreCase(\"fel\") ---");
        speciesRepository.findByLatinNameContainingIgnoreCase("fel")
                .forEach(s -> System.out.println(s.getCommonName()));

        System.out.println("\n--- Test findAllOrderByCommonNameAsc ---");
        speciesRepository.findAllOrderByCommonNameAsc()
                .forEach(s -> System.out.println(s.getCommonName()));

        System.out.println("\n--- Test findByCommonNameLike(\"cha\") ---");
        speciesRepository.findByCommonNameLike("cha")
                .forEach(s -> System.out.println(s.getCommonName()));

        System.out.println("\n--- Test countBySex('F') ---");
        Long countFemelles = animalRepository.countBySex("F");
        System.out.println("Nombre de femelles : " + countFemelles);

        System.out.println("\n--- Test belongsToSomeone(3) ---");
        Boolean appartient = animalRepository.belongsToSomeone(3);
        System.out.println("L’animal 3 appartient à quelqu’un ? " + appartient);

        System.out.println("\n--- Test findBySpecies_Id(1) ---");
        animalRepository.findBySpecies_Id(1)
                .forEach(a -> System.out.println(a.getName()));

        System.out.println("\n--- Test findByAgeBetween(10, 40) ---");
        personRepository.findByAgeBetween(10, 40)
                .forEach(p -> System.out.println(p.getFirstname()));

        System.out.println("\n--- Test findByLastnameOrFirstname(\"Martin\", \"Alice\") ---");
        personRepository.findByLastnameOrFirstname("Martin", "Alice")
                .forEach(p -> System.out.println(p.getLastname() + " " + p.getFirstname()));

        System.out.println("\n--- Test findByAgeGreaterThanEqual(18) ---");
        personRepository.findByAgeGreaterThanEqual(18)
                .forEach(p -> System.out.println(p.getFirstname()));

        System.out.println("\n--- Test RoleRepository.findAll ---");
        roleRepository.findAll()
                .forEach(r -> System.out.println(r.getLabel()));

        System.out.println("\n--- Avant suppression des personnes sans animaux ---");
        personRepository.findAll().forEach(p ->
                System.out.println(p.getId() + " - " + p.getFirstname() +
                        " (animaux: " + p.getAnimals().size() + ")")
        );

        System.out.println("\n--- Suppression des personnes sans animaux ---");
        personRepository.deletePersonsWithoutAnimals();

        System.out.println("\n--- Après suppression des personnes sans animaux ---");
        personRepository.findAll().forEach(p ->
                System.out.println(p.getId() + " - " + p.getFirstname() +
                        " (animaux: " + p.getAnimals().size() + ")")
        );

        System.out.println("\n--- Supprimer une personne par son nom ---");
        personRepository.deleteByLastname("Dupont");
    }
}
// Compare this snippet from src/main/java/org/example/bestioles/Repository/PersonRepositoryCustomImpl.java: