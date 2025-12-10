package org.example.bestioles.Repository;

import org.example.bestioles.model.Person;
import org.springframework.data.repository.CrudRepository;

public interface PersonRepository extends CrudRepository<Person, Integer> {}

