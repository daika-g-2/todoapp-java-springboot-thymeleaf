package jp.co.dk.todoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication
public class TodoappJavaSpringbootThymeleafApplication {

	public static void main(String[] args) {
		SpringApplication.run(TodoappJavaSpringbootThymeleafApplication.class, args);

		// メソッド開始直後に出すとなぜか２行でるので後ろにした。
		log.info("アプリ起動 {}", "v0.0.0");
	}

}
