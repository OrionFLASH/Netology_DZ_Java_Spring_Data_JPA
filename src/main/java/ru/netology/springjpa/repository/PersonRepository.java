package ru.netology.springjpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.netology.springjpa.model.Person;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий Spring Data JPA.
 * Содержит встроенные CRUD-методы JpaRepository и дополнительные методы-запросы из задания.
 */
public interface PersonRepository extends JpaRepository<Person, Long> {

    /**
     * Возвращает всех людей, проживающих в указанном городе.
     */
    List<Person> findByCityIgnoreCase(String city);

    /**
     * Возвращает людей младше указанного возраста с сортировкой по возрастанию возраста.
     */
    List<Person> findByAgeLessThanOrderByAgeAsc(Integer age);

    /**
     * Возвращает человека по сочетанию имени и фамилии.
     * Используется Optional, так как запись может отсутствовать.
     */
    Optional<Person> findByNameIgnoreCaseAndSurnameIgnoreCase(String name, String surname);
}

