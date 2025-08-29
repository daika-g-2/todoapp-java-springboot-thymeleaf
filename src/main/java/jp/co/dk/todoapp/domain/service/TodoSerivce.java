package jp.co.dk.todoapp.domain.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.dk.todoapp.domain.model.person.PersonId;
import jp.co.dk.todoapp.domain.model.todo.DueDate;
import jp.co.dk.todoapp.domain.model.todo.Task;
import jp.co.dk.todoapp.domain.model.todo.Todo;
import jp.co.dk.todoapp.domain.model.todo.TodoEntity;
import jp.co.dk.todoapp.domain.model.todo.TodoId;
import jp.co.dk.todoapp.domain.model.todo.TodoRepositoryIF;
import jp.co.dk.todoapp.domain.model.todo.Todos;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TodoSerivce {

	TodoRepositoryIF todoRepository;

	/**
	 * やることリストの中からステータスが未完了(1)のものを全て取得する。
	 * 
	 * @return 未完了リスト
	 */
	public Todos getTodoList() {
		List<TodoEntity> todoList = todoRepository.findByStatusId(1);
		log.debug("Repository#findAll()の結果:[{}]", todoList.size());

		List<Todo> tempList = todoList.stream().map(e -> {
			Todo todo = new Todo(TodoId.of(e.getId()), new Task(e.getTask()), new DueDate(e.getDueDate()),
					PersonId.of(e.getPersonId()));
			return todo;
		}).collect(Collectors.toList());

		Todos todos = new Todos(tempList);
		return todos;
	}

	public Todo getTodo(TodoId targetTodoId) {
		TodoEntity entity = todoRepository.findById(targetTodoId.getValue()).orElseThrow();
		return new Todo(TodoId.of(entity.getId()), Task.of(entity.getTask()), DueDate.of(entity.getDueDate()),
				PersonId.of(entity.getPersonId()));
	}

	@Transactional
	public TodoId deleteTodo(TodoId deleteTargetTodoId) {
		updateTodo(deleteTargetTodoId, 9);
		return deleteTargetTodoId;
	}

	@Transactional
	public TodoId finishTodo(TodoId finishTargetTodoId) {
		updateTodo(finishTargetTodoId, 2);
		return finishTargetTodoId;

	}

	@Transactional
	public TodoId update(Todo todo) {
		TodoEntity base = todoRepository.findById(todo.getTodoId()).orElseThrow();

		TodoEntity updateFor = new TodoEntity(base.getId(), todo.getTask(), todo.getDueDate(), todo.getPersonId(),
				base.getStatusId(),
				base.getCreatedAt(), base.getCreatedBy(), LocalDateTime.now(), 999L);

		log.debug("{}", updateFor);
		todoRepository.save(updateFor);

		return TodoId.of(updateFor.getId());
	}

	@Transactional
	public TodoId create(Todo todo) {
		TodoEntity addFor = new TodoEntity(null, todo.getTask(), todo.getDueDate(), todo.getPersonId(),
				1L, LocalDateTime.now(), 999L, null, null);

		log.debug("{}", addFor);
		TodoEntity added = todoRepository.save(addFor);

		return TodoId.of(added.getId());
	}

	private TodoId updateTodo(TodoId targetTodoId, int updateForStatus) {
		TodoEntity updateTargetEntity = todoRepository.findById(targetTodoId.getValue()).orElseThrow();

		updateTargetEntity.setStatusId(updateForStatus);
		updateTargetEntity.setUpdatedAt(LocalDateTime.now());
		updateTargetEntity.setUpdatedBy(999L);

		todoRepository.save(updateTargetEntity);

		return targetTodoId;
	}

}
