package jp.co.dk.todoapp.domain.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import jp.co.dk.todoapp.domain.model.person.Person;
import jp.co.dk.todoapp.domain.model.person.PersonEntity;
import jp.co.dk.todoapp.domain.model.person.PersonId;
import jp.co.dk.todoapp.domain.model.person.PersonName;
import jp.co.dk.todoapp.domain.model.person.PersonRepositoryIF;
import jp.co.dk.todoapp.domain.model.person.Persons;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Service
public class PersonService {

	PersonRepositoryIF personRepository;

	public Persons getAllPerson() {

		List<PersonEntity> personEntities = personRepository.findAll();

		List<Person> tempList = personEntities.stream().map(e -> {
			return new Person(PersonId.of(e.getPersonId()), PersonName.of(e.getName()));
		}).collect(Collectors.toList());

		return new Persons(tempList);
	}
}
