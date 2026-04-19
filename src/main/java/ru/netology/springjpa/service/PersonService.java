package ru.netology.springjpa.service;

import org.springframework.stereotype.Service;
import ru.netology.springjpa.model.Person;
import ru.netology.springjpa.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

/**
 * Сервисный слой для изоляции контроллера от прямой работы с репозиторием.
 * Здесь расположены операции чтения/записи и единая точка для бизнес-правил.
 */
@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    public Optional<Person> getPersonById(Long id) {
        return personRepository.findById(id);
    }

    public Person createPerson(Person person) {
        return personRepository.save(person);
    }

    public Optional<Person> updatePerson(Long id, Person updatedPerson) {
        return personRepository.findById(id).map(existing -> {
            // Обновляем только доменные поля, не трогая идентификатор записи.
            existing.setName(updatedPerson.getName());
            existing.setSurname(updatedPerson.getSurname());
            existing.setAge(updatedPerson.getAge());
            existing.setCity(updatedPerson.getCity());
            return personRepository.save(existing);
        });
    }

    public boolean deletePerson(Long id) {
        if (!personRepository.existsById(id)) {
            return false;
        }
        personRepository.deleteById(id);
        return true;
    }

    public List<Person> getByCity(String city) {
        return personRepository.findByCityIgnoreCase(city);
    }

    public List<Person> getByAgeLessThan(Integer age) {
        return personRepository.findByAgeLessThanOrderByAgeAsc(age);
    }

    public Optional<Person> getByNameAndSurname(String name, String surname) {
        return personRepository.findByNameIgnoreCaseAndSurnameIgnoreCase(name, surname);
    }
}

