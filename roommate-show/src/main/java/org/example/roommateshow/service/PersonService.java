package org.example.roommateshow.service;

import org.example.roommateshow.person.Person;

import java.util.List;

/**
 * Service interface for person-related business operations.
 */
public interface PersonService {

    /**
     * Get all persons with their details.
     *
     * @return list of all persons
     */
    List<Person> getPersonList();
}
