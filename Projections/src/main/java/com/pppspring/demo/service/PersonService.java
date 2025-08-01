package com.pppspring.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pppspring.demo.dto.NamesOnlyDTO;
import com.pppspring.demo.entity.Person;
import com.pppspring.demo.repository.PersonRepository;
import com.pppspring.demo.repository.PersonRepository.NamesOnly;
import com.pppspring.demo.repository.PersonRepository.PersonSummary;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    // Create or update a person
    public Person save(Person person) {
        return personRepository.save(person);
    }

    // Find all persons
    public Collection<Person> findAll() {
        return personRepository.findAll();
    }

    // Find a person by ID
    public Person findById(UUID id) {
        Optional<Person> personOptional = personRepository.findById(id);
        return personOptional.orElse(null); // null if not found
    }

    // Update a person
    public Person update(Person person) {
        return personRepository.save(person);
    }

    // Delete a person by ID
    public void deleteById(UUID id) {
        personRepository.deleteById(id);
    }

    // Find persons by last name
    public Collection<NamesOnly> findByLastname(String lastname) {
        return personRepository.findByLastname(lastname);
    }

    // Find persons by first name
    public Collection<PersonSummary> findByFirstname(String firstname) {
        return personRepository.findByFirstname(firstname);
    }

    // Find persons by last name starting with a prefix (using DTO)
    public Collection<NamesOnlyDTO> findByLastnameStartingWith(String prefix) {
        return personRepository.findByLastnameStartingWith(prefix);
    }

    // Dynamic projection for finding persons by last name
    public Collection<?> findByLastname(String lastname, Class<?> type) {
        return personRepository.findByLastname(lastname, type);
    }
}