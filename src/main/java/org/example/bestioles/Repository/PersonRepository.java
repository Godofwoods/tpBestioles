package org.example.bestioles.Repository;

import org.example.bestioles.model.Person;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends CrudRepository<Person, Integer> {



    Iterable<Person> findByLastNameOrFirstName(String lastName, String firstName);

    Iterable<Person> findByAgeGreaterThanEqual(int age);

}

