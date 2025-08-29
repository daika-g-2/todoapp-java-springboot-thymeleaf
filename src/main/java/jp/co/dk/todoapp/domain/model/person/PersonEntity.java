package jp.co.dk.todoapp.domain.model.person;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "person")
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
@Data
@NoArgsConstructor
public class PersonEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	long personId;

	String name;

}
