package org.example.bestioles.Repository;

import org.example.bestioles.model.Animal;
import org.springframework.data.repository.CrudRepository;


public interface AnimalRepository extends CrudRepository<Animal, Integer> {}

