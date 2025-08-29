
DROP TABLE IF EXISTS todo_list;
DROP TABLE IF EXISTS status;
DROP TABLE IF EXISTS person;

CREATE TABLE person (
  person_id INT NOT NULL PRIMARY KEY,
  name VARCHAR(10) NOT NULL
);

CREATE TABLE status (
  status_id INT NOT NULL PRIMARY KEY,
  status varchar(100) NOT NULL
);


create table IF NOT EXISTS todo_list (
id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
task VARCHAR(100) NOT NULL ,
due_date DATE NOT NULL ,
person_id INT NOT NULL ,
status_id INT NOT NULL ,
created_at TIMESTAMP NOT NULL  DEFAULT CURRENT_TIMESTAMP,
created_by INT NOT NULL ,
updated_at TIMESTAMP  ,
updated_by INT  ,
FOREIGN KEY (person_id) REFERENCES person(person_id),
FOREIGN KEY (status_id) REFERENCES status(status_id)
);


insert into person values
(1,'担当 一郎'),
(2,'担当 二郎'),
(3,'担当 三郎'),
(4,'担当 四郎'),
(999, 'システム 管理者')
;

insert into status values
(1,'未完'),
(2,'完了'),
(9,'削除')
;
