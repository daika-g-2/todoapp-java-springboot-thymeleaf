package jp.co.dk.todoapp.domain.model.todo;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "todo_list")
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;

	String task;

	LocalDate dueDate;

	long personId;

	long statusId;

	LocalDateTime createdAt;

	Long createdBy;

	LocalDateTime updatedAt;

	Long updatedBy;

	public TodoEntity(String task, LocalDate dueDate, int personId, int statusId, LocalDateTime createdAt,
			Long createdBy, LocalDateTime updatedAt, Long updatedBy) {
		this.task = task;
		this.dueDate = dueDate;
		this.personId = personId;
		this.statusId = statusId;
		this.createdAt = createdAt;
		this.createdBy = createdBy;
		this.updatedAt = updatedAt;
		this.updatedBy = updatedBy;
	}

}
