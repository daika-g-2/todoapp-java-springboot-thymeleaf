package jp.co.dk.todoapp.web;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TodoViewModel {

	Long todoId;

	@NotNull(message = "期限は必須です。")
	LocalDate dueDate;

	@NotBlank(message = "やることは必須です。")
	@Size(max = 100, message = "やることは100文字以内の入力にしてください。")
	String task;

	@NotNull(message = "やるひとは必須です。")
	long personId;

	public static TodoViewModel newViewModel(LocalDate dueDate, String task, long perspnId) {
		return new TodoViewModel(null, dueDate, task, perspnId);
	}

	public static TodoViewModel editViewModel(long todoId, LocalDate dueDate, String task, long perspnId) {
		return new TodoViewModel(todoId, dueDate, task, perspnId);
	}

}
