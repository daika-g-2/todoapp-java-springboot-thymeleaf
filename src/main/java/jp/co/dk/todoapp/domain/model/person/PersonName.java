package jp.co.dk.todoapp.domain.model.person;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Getter
@EqualsAndHashCode
@ToString
public class PersonName {

	String value;

	public static PersonName of(String value) {
		if (value == null) {
			throw new IllegalArgumentException("パラメータエラーです。[null]");
		}
		return new PersonName(value);
	}

}
