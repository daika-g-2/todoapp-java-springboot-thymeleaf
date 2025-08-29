package jp.co.dk.todoapp.web;

import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jp.co.dk.todoapp.app.TodoApp;
import jp.co.dk.todoapp.domain.model.person.Persons;
import jp.co.dk.todoapp.domain.model.todo.Todo;
import jp.co.dk.todoapp.domain.model.todo.TodoId;
import jp.co.dk.todoapp.domain.service.PersonService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Controller
public class TodoAppController {

	private static final long INIT_PERSON_ID = 1L;

	TodoApp todoApp;

	PersonService personService;

	@GetMapping(path = TodoAppUrl.TOP_URL)
	public String top() {
		// トップページへのアクセスはリダイレクトで一覧へ。
		return TodoAppUrl.REDIRECT_LIST_URL;
	}

	@GetMapping(path = TodoAppUrl.LIST_URL)
	public ModelAndView list() {
		TodoList todoList = todoApp.getList();
		Map<Long, String> personMap = getPersonSelectOptions().toMap();
		ModelAndView mav = new ModelAndView(TodoAppUrl.LIST_VIEW);

		log.debug("personMap:{}", personMap);

		mav.addObject("todoList", todoList.getList());
		mav.addObject("personMap", personMap);
		return mav;
	}

	@GetMapping(path = TodoAppUrl.FINISH_URL)
	public String finish(@PathVariable(required = true) long id) {
		todoApp.finishTodo(TodoId.of(id));
		return TodoAppUrl.REDIRECT_LIST_URL;
	}

	@GetMapping(path = TodoAppUrl.DELETE_URL)
	public String delete(@PathVariable(required = true) long id) {
		todoApp.deleteTodo(TodoId.of(id));
		return TodoAppUrl.REDIRECT_LIST_URL;
	}

	@GetMapping(path = TodoAppUrl.ADD_URL)
	public ModelAndView goAdd() {
		TodoViewModel todoViewModel = TodoViewModel.newViewModel(null, null, INIT_PERSON_ID);
		PersonSelectOptions persons = getPersonSelectOptions();

		ModelAndView mav = new ModelAndView(TodoAppUrl.UPDATE_VIEW);
		mav.addObject("todoViewModel", todoViewModel);
		mav.addObject("persons", persons);
		return mav;
	}

	@GetMapping(path = TodoAppUrl.EDIT_URL)
	public ModelAndView goEdit(@PathVariable(required = true) long id) {
		Todo todo = todoApp.getUpdateData(TodoId.of(id));

		TodoViewModel todoViewModel = TodoViewModel.editViewModel(todo.getTodoId(), todo.getDueDate(), todo.getTask(),
				todo.getPersonId());
		PersonSelectOptions persons = getPersonSelectOptions();

		log.debug("{}", todoViewModel);
		log.debug("{}", persons);

		ModelAndView mav = new ModelAndView(TodoAppUrl.UPDATE_VIEW);
		mav.addObject("todoViewModel", todoViewModel);
		mav.addObject("persons", persons);
		return mav;
	}

	@PostMapping(path = TodoAppUrl.UPDATE_URL)
	public String update(@Valid @ModelAttribute TodoViewModel todoViewModel, BindingResult br, Model model) {

		if (br.hasErrors()) {
			PersonSelectOptions persons = getPersonSelectOptions();
			model.addAttribute("persons", persons);
			return TodoAppUrl.UPDATE_VIEW;
		}

		if (todoViewModel.getTodoId() == null) {
			log.debug("データを追加します。{}", todoViewModel);
			todoApp.add(todoViewModel);
		} else {
			log.debug("データを更新します。{}", todoViewModel);
			todoApp.update(todoViewModel);
		}

		return TodoAppUrl.REDIRECT_LIST_URL;
	}

	private PersonSelectOptions getPersonSelectOptions() {
		Persons persons = personService.getAllPerson();
		return PersonSelectOptions.create(persons);
	}

}
