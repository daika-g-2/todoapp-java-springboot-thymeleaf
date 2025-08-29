package jp.co.dk.todoapp.domain.model.todo;

import java.time.LocalDate;

import jp.co.dk.todoapp.domain.model.person.PersonId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class Todo {

	TodoId todoId;

	Task task;

	DueDate dudate;

	PersonId personId;

	public long getTodoId() {
		return todoId.getValue();
	}

	public String getTask() {
		return task.getValue();
	}

	public LocalDate getDueDate() {
		return dudate.getValue();
	}

	public long getPersonId() {
		return personId.getValue();
	}

}
