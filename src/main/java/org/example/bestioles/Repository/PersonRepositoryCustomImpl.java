package org.example.bestioles.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.bestioles.model.Person;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Repository
public class PersonRepositoryCustomImpl implements PersonRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    private static final String[] FIRSTNAMES = {
            "Alice", "Bob", "Charlie", "David", "Emma", "Florian", "Lucas", "Sophie"
    };
    private static final String[] LASTNAMES = {
            "Martin", "Dupont", "Bernard", "Leroy", "Roche", "Moreau", "Garnier"
    };

    private final Random random = new Random();

    @Override
    @Transactional
    public void deletePersonsWithoutAnimals() {
        String sql = """
                DELETE FROM person
                WHERE id NOT IN (SELECT DISTINCT person_id FROM person_animals)
                """;
        entityManager.createNativeQuery(sql).executeUpdate();
    }

    @Override
    @Transactional
    public void generateRandomPersons(int count) {

        for (int i = 0; i < count; i++) {

            Person p = new Person();

            p.setFirstname(FIRSTNAMES[random.nextInt(FIRSTNAMES.length)]);
            p.setLastname(LASTNAMES[random.nextInt(LASTNAMES.length)]);
            p.setAge(10 + random.nextInt(70));
            p.setLogin("user" + System.nanoTime());
            p.setMdp("pwd" + random.nextInt(100000));
            p.setActive((byte) 1);

            entityManager.persist(p);

            // Toutes les 20 insertions : flush + clear (recommandé)
            if (i % 20 == 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
    }
}
