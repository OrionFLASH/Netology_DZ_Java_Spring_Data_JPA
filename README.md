# Учебный проект: Spring Data JPA (Netology)

Проект реализует основное задание Netology по теме `Spring Data JPA`: CRUD API для сущности `Person`, методы-запросы репозитория, миграции Flyway и запуск PostgreSQL через Docker Compose.

## Формулировка задачи и техническое задание

Полный исходный текст задания сохранен в `Docs/netology-spring-jpa-task.md`.

Ключевые требования задания:

- реализовать репозиторий на Spring Data JPA с CRUD и дополнительными методами-запросами;
- реализовать соответствующие endpoint-ы контроллера;
- добавить миграции схемы и тестовых данных;
- добавить `docker-compose` для БД.

## Структура проекта

- `src/main/java/ru/netology/springjpa` — исходный код приложения.
- `src/main/resources` — конфигурация приложения, логирование, миграции Flyway.
- `src/main/resources/db/migration` — SQL-миграции.
- `src/test/java/ru/netology/springjpa` — тесты приложения.
- `Docs` — исходные материалы задания.
- `docker-compose.yml` — локальный запуск PostgreSQL.
- `.env.example` — шаблон переменных окружения для БД.

## Подробное описание решения

### 1) Доменная модель

Сущность `Person` хранится в таблице `persons` и содержит:

- `id` — идентификатор (PK, auto increment);
- `name` — имя;
- `surname` — фамилия;
- `age` — возраст;
- `city` — город проживания.

### 2) Репозиторий

Интерфейс `PersonRepository` расширяет `JpaRepository<Person, Long>`, поэтому уже содержит стандартные CRUD-операции.

Дополнительно реализованы методы:

- `findByCityIgnoreCase(String city)` — выборка по городу;
- `findByAgeLessThanOrderByAgeAsc(Integer age)` — выборка моложе заданного возраста с сортировкой по возрасту;
- `findByNameIgnoreCaseAndSurnameIgnoreCase(String name, String surname)` — поиск по имени и фамилии с `Optional`.

### 3) Сервисный слой

Класс `PersonService` инкапсулирует работу с репозиторием и содержит:

- методы CRUD;
- методы выборки по условиям задания;
- безопасное обновление записи по `id`.

### 4) REST-контроллер

`PersonController` публикует API:

- `GET /api/persons` — список всех записей;
- `GET /api/persons/{id}` — получить по id;
- `POST /api/persons` — создать запись;
- `PUT /api/persons/{id}` — обновить запись;
- `DELETE /api/persons/{id}` — удалить запись;
- `GET /api/persons/by-city?city=Moscow` — фильтр по городу;
- `GET /api/persons/younger-than?age=30` — фильтр по возрасту;
- `GET /api/persons/by-name-surname?name=Иван&surname=Иванов` — поиск по имени и фамилии.

### 5) Миграции

Используется Flyway:

- `V1__create_persons_table.sql` — создание таблицы `persons`;
- `V2__insert_test_data.sql` — заполнение тестовыми данными.

### 6) Логирование

Настроено через `logback-spring.xml`:

- INFO-лог: `log/INFO_application_YYYYMMDD_HH.log`;
- DEBUG-лог: `log/DEBUG_application_YYYYMMDD_HH.log`;
- формат DEBUG-строки:
  `дата время - [уровень] - сообщение [class: <имя класса> | def: <имя функции>]`.

## Полный список ключевых классов, переменных и функций

### `SpringJpaRepositoryApplication`

- `main(String[] args)` — точка входа приложения.

### `Person`

Поля:

- `Long id`;
- `String name`;
- `String surname`;
- `Integer age`;
- `String city`.

Методы:

- геттеры/сеттеры для всех полей;
- конструктор без аргументов;
- конструктор `Person(String name, String surname, Integer age, String city)`.

Пример использования:

```java
Person person = new Person("Иван", "Иванов", 24, "Moscow");
```

### `PersonRepository`

Методы:

- `List<Person> findByCityIgnoreCase(String city)`;
- `List<Person> findByAgeLessThanOrderByAgeAsc(Integer age)`;
- `Optional<Person> findByNameIgnoreCaseAndSurnameIgnoreCase(String name, String surname)`.

Пример использования:

```java
List<Person> people = personRepository.findByCityIgnoreCase("Moscow");
```

### `PersonService`

Методы:

- `List<Person> getAllPersons()`;
- `Optional<Person> getPersonById(Long id)`;
- `Person createPerson(Person person)`;
- `Optional<Person> updatePerson(Long id, Person updatedPerson)`;
- `boolean deletePerson(Long id)`;
- `List<Person> getByCity(String city)`;
- `List<Person> getByAgeLessThan(Integer age)`;
- `Optional<Person> getByNameAndSurname(String name, String surname)`.

### `PersonController`

Методы endpoint-ов:

- `getAllPersons()`;
- `getPersonById(Long id)`;
- `createPerson(Person person)`;
- `updatePerson(Long id, Person person)`;
- `deletePerson(Long id)`;
- `getByCity(String city)`;
- `getByAgeLessThan(Integer age)`;
- `getByNameAndSurname(String name, String surname)`.

## Установка и запуск

### 1. Подготовка окружения

```bash
cp .env.example .env
```

При необходимости измените значения переменных БД в `.env`.

### 2. Запуск PostgreSQL

```bash
docker compose up -d
```

### 3. Сборка и запуск приложения

```bash
mvn spring-boot:run
```

### 4. Проверка URL

- `http://localhost:8080/api/persons`
- `http://localhost:8080/api/persons/by-city?city=Moscow`
- `http://localhost:8080/api/persons/younger-than?age=30`
- `http://localhost:8080/api/persons/by-name-surname?name=Иван&surname=Иванов`

## Сценарии тестирования и ожидаемое поведение

1. **Получение всех пользователей**  
   `GET /api/persons` возвращает массив записей из БД.
2. **Фильтр по городу**  
   `GET /api/persons/by-city?city=Moscow` возвращает только жителей указанного города.
3. **Фильтр по возрасту**  
   `GET /api/persons/younger-than?age=30` возвращает записи младше 30 и в порядке возрастания возраста.
4. **Поиск по имени и фамилии**  
   `GET /api/persons/by-name-surname?...` возвращает запись или `404`, если не найдено.
5. **CRUD-проверка**
    - `POST` создает запись;
    - `PUT` изменяет запись;
    - `DELETE` удаляет запись.

## Проверка соответствия заданию

Проверка выполнена по основному заданию Netology (обязательная часть):

- репозиторий переведен на Spring Data JPA и содержит CRUD;
- реализованы 3 обязательных метода-запроса (`city`, `age <`, `name + surname -> Optional`);
- контроллер содержит endpoint-ы под новые методы;
- добавлены миграции схемы и тестовых данных;
- добавлен `docker-compose.yml` для запуска PostgreSQL.

Результат автоматической проверки:

- команда `mvn test` выполнена успешно (`BUILD SUCCESS`).

Примечание:

- дополнительные задания (JPQL и native SQL) являются необязательными и в данную версию не включены.

## История версий (version control)

### v1.0.0

- создано Spring Boot приложение с JPA-репозиторием;
- реализованы обязательные методы-запросы по `city`, `age`, `name + surname`;
- добавлены endpoint-ы контроллера для CRUD и фильтрации;
- подключены Flyway-миграции и тестовые данные;
- добавлен `docker-compose` для PostgreSQL;
- настроено файловое логирование уровней INFO и DEBUG;
- подготовлена документация в `README.md` и `Docs/`.

## Полезные ссылки

- [Исходное задание Netology](https://github.com/netology-code/jd-homeworks/tree/master/spring-jpa)

