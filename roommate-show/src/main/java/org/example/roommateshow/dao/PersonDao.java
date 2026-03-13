package org.example.roommateshow.dao;

import org.example.roommateshow.person.Person;

import java.util.List;

/**
 * Data Access Object interface for Person entities.
 * Provides abstraction for data retrieval operations.
 */
public interface PersonDao {

    /**
     * Retrieve all persons from the data source.
     *
     * @return list of all persons
     */
    List<Person> findAll();
}
