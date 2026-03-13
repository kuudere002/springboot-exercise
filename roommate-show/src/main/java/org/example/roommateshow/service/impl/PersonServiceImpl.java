package org.example.roommateshow.service.impl;

import org.example.roommateshow.dao.PersonDao;
import org.example.roommateshow.person.Person;
import org.example.roommateshow.service.PersonService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of PersonService.
 * Handles business logic and delegates data access to Dao layer.
 */
@Service
public class PersonServiceImpl implements PersonService {

    private final PersonDao personDao;

    public PersonServiceImpl(PersonDao personDao) {
        this.personDao = personDao;
    }

    @Override
    public List<Person> getPersonList() {
        return personDao.findAll();
    }
}
