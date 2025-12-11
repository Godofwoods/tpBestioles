package org.example.bestioles.Repository;

import org.example.bestioles.model.Animal;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AnimalRepository extends CrudRepository<Animal, Integer> {

    Iterable<Animal> findBySpecies_Id(Integer speciesId);

    Iterable<Animal> findByColorIn(Iterable<String> colors);

}

