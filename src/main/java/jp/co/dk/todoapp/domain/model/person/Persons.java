package jp.co.dk.todoapp.domain.model.person;

import java.util.Collections;
import java.util.List;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Getter
@ToString
public class Persons {

	List<Person> list;

	public Persons(List<Person> list) {
		if (list == null) {
			this.list = Collections.emptyList();
		} else {
			this.list = list;
		}
	}

}
