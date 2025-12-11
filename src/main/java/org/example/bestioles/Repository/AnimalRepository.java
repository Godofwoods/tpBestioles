package org.example.bestioles.Repository;

import org.example.bestioles.model.Animal;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AnimalRepository extends CrudRepository<Animal, Integer> {

    Iterable<Animal> findBySpecies_Id(Integer speciesId);

    Iterable<Animal> findByColorIn(Iterable<String> colors);

    @Query("SELECT COUNT(a) FROM Animal a WHERE a.sex = :sex")
    Long countBySex(@Param("sex") String sex);

    @Query("""
           SELECT CASE WHEN COUNT(p) > 0 THEN TRUE ELSE FALSE END
           FROM Person p
           JOIN p.animals a
           WHERE a.id = :animalId
           """)
    Boolean belongsToSomeone(@Param("animalId") Integer animalId);
}
