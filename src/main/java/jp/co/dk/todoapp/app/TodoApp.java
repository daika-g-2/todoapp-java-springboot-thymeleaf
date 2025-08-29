package jp.co.dk.todoapp.app;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import jp.co.dk.todoapp.domain.model.person.PersonId;
import jp.co.dk.todoapp.domain.model.todo.DueDate;
import jp.co.dk.todoapp.domain.model.todo.Task;
import jp.co.dk.todoapp.domain.model.todo.Todo;
import jp.co.dk.todoapp.domain.model.todo.TodoId;
import jp.co.dk.todoapp.domain.model.todo.Todos;
import jp.co.dk.todoapp.domain.service.TodoSerivce;
import jp.co.dk.todoapp.web.TodoList;
import jp.co.dk.todoapp.web.TodoViewModel;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TodoApp {

	TodoSerivce todoService;

	public TodoList getList() {
		Todos todos = todoService.getTodoList();
		List<TodoViewModel> tempList = todos.getList().stream().map(e -> {
			TodoViewModel m = new TodoViewModel();
			m.setTodoId(e.getTodoId());
			m.setTask(e.getTask());
			m.setDueDate(e.getDueDate());
			m.setPersonId(e.getPersonId());
			return m;
		}).collect(Collectors.toList());

		TodoList todoList = new TodoList();
		todoList.setList(tempList);
		return todoList;
	}

	public long deleteTodo(TodoId todoId) {
		long deletedId = todoService.deleteTodo(todoId).getValue();
		return deletedId;
	}

	public long finishTodo(TodoId todoId) {
		long finishedId = todoService.finishTodo(todoId).getValue();
		return finishedId;
	}

	public Todo getUpdateData(TodoId todoId) {
		return todoService.getTodo(todoId);
	}

	public long update(TodoViewModel viewModel) {
		Todo editData = new Todo(TodoId.of(viewModel.getTodoId()), Task.of(viewModel.getTask()),
				DueDate.of(viewModel.getDueDate()),
				PersonId.of(viewModel.getPersonId()));

		todoService.update(editData);

		return viewModel.getTodoId();
	}

	public void add(TodoViewModel viewModel) {
		Todo editData = new Todo(null, Task.of(viewModel.getTask()),
				DueDate.of(viewModel.getDueDate()),
				PersonId.of(viewModel.getPersonId()));

		todoService.create(editData);
	}

}
