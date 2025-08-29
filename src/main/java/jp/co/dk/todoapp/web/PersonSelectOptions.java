package jp.co.dk.todoapp.web;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import jp.co.dk.todoapp.domain.model.person.Persons;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Getter
@ToString
public class PersonSelectOptions {

	List<ValueAndText> list;

	public static PersonSelectOptions create(Persons persons) {
		List<ValueAndText> tempList = persons.getList().stream().map(e -> {
			ValueAndText vat = new ValueAndText(e.getId().getValue(), e.getName().getValue());
			return vat;
		}).collect(Collectors.toUnmodifiableList());

		return new PersonSelectOptions(tempList);
	}

	public Map<Long, String> toMap() {
		return this.list.stream().collect(Collectors.toMap(ValueAndText::getValue, ValueAndText::getText));
	}

}
