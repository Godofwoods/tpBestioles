package org.example.bestioles.Repository;

import org.example.bestioles.model.Person;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends CrudRepository<Person, Integer>, PersonRepositoryCustom {

    Iterable<Person> findByLastnameOrFirstname(String lastname, String firstname);

    Iterable<Person> findByAgeGreaterThanEqual(int age);

    @Query("SELECT p FROM Person p WHERE p.age BETWEEN :minAge AND :maxAge")
    Iterable<Person> findByAgeBetween(@Param("minAge") int minAge, @Param("maxAge") int maxAge);


    @Modifying
    void deleteByLastname(String name);
}

