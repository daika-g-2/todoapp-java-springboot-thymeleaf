package jp.co.dk.todoapp.domain.model.person;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepositoryIF extends JpaRepository<PersonEntity, Long> {

	List<PersonEntity> findAll();

}
