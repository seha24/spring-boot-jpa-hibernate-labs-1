package com.seha.springboot.crud;

import com.seha.springboot.crud.dao.StudentDAO;
import com.seha.springboot.crud.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootJpaHibernateLabs1Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootJpaHibernateLabs1Application.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
		return runner -> {

			createStudent(studentDAO);

		};
	}

	private void createStudent(StudentDAO studentDAO) {
		//create student obj
		System.out.println("creating student object...");
		Student student1 = new Student("Jack","Doe","jack@seha.com");

		//save student obj in db
		System.out.println("creating new student object...");
		studentDAO.save(student1);

		//display id of the saved student obj
		System.out.println("student is saved! the generated id is: " + student1.getId());

	}
}











