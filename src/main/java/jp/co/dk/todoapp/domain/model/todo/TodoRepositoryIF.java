package jp.co.dk.todoapp.domain.model.todo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepositoryIF extends JpaRepository<TodoEntity, Long> {

	/**
	 * todo_listテーブルから全件取得します。
	 */
	List<TodoEntity> findAll();

	List<TodoEntity> findByStatusId(int statusId);

	Optional<TodoEntity> findById(long id);

}
