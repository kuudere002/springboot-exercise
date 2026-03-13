package org.example.roommateshow.dao.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.roommateshow.dao.PersonDao;
import org.example.roommateshow.person.Person;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.List;

/**
 * File-based implementation of PersonDao.
 * Reads person data from the roommate.json file.
 */
@Repository
public class FilePersonDao implements PersonDao {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<Person> findAll() {
        try (InputStream is = new ClassPathResource("roommate.json").getInputStream()) {
            return objectMapper.readValue(is, new TypeReference<List<Person>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to read person data from file", e);
        }
    }
}
