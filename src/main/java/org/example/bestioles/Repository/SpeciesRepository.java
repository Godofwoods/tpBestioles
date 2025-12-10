package org.example.bestioles.Repository;

import org.example.bestioles.model.Species;
import org.springframework.data.repository.CrudRepository;

public interface SpeciesRepository extends CrudRepository<Species, Integer> {}

