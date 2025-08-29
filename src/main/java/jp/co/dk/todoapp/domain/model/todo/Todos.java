package jp.co.dk.todoapp.domain.model.todo;

import java.util.Collections;
import java.util.List;

import lombok.AccessLevel;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@ToString
public class Todos {

	List<Todo> list;

	public Todos(List<Todo> list) {
		if (list == null || list.isEmpty()) {
			this.list = Collections.emptyList();
		} else {
			this.list = list;
		}
	}

	public List<Todo> getList() {
		return Collections.unmodifiableList(this.list);
	}

}
