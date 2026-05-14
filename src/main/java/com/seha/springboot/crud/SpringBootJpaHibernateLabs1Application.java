package com.seha.springboot.crud;

import com.seha.springboot.crud.dao.StudentDAO;
import com.seha.springboot.crud.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class SpringBootJpaHibernateLabs1Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootJpaHibernateLabs1Application.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
		return runner -> {

			//createStudent(studentDAO);

			//createMultipleStudents(studentDAO);

			//readStudent(studentDAO);

			//queryForStudents(studentDAO);

			//queryForStudentsByLastName(studentDAO);

			//updateStudent(studentDAO);

			//deleteStudent(studentDAO);

			deleteAllStudents(studentDAO);

		};
	}

	private void deleteAllStudents(StudentDAO studentDAO) {
		System.out.println("deleting all students from table...");
		int numRowsDeleted = studentDAO.deleteAll();
		System.out.println("number of rows deleted is: " + numRowsDeleted);
	}

	private void deleteStudent(StudentDAO studentDAO) {

		int studentId1 = 3;
		System.out.println("deleting student with id: " + studentId1);
		studentDAO.delete(studentId1);

	}

	private void updateStudent(StudentDAO studentDAO) {
		String newLastName1 = "Sparrow";

		// retrieve student based on the id (primary key)
		int studentId1 = 1;
		System.out.println("retrieving student with id: " + studentId1);
		Student retrievedStudent1 = studentDAO.findById(studentId1);

		//change last name
		System.out.println("changing last name to: " + newLastName1);
		retrievedStudent1.setLastName(newLastName1);

		//update the student table
		System.out.println("updating student table...");
		studentDAO.update(retrievedStudent1);

		//display the updated student
		System.out.println(retrievedStudent1);

	}

	private void queryForStudentsByLastName(StudentDAO studentDAO) {
		String chosenLastName1 = "Teach";

		//retrieve all students
		System.out.println("retrieving all students with lastname " + chosenLastName1);
		List<Student> studentsList1 = studentDAO.findByLastName(chosenLastName1);

		//display all students with for each
		for (var student : studentsList1) {
			System.out.println(student);
		}

	}

	private void queryForStudents(StudentDAO studentDAO) {
		//retrieve all students
		System.out.println("retrieve all students...");
		List<Student> studentsList1 = studentDAO.findAll();

		//display all students with for each
		for (var student : studentsList1) {
			System.out.println(student);
		}

	}

	private void readStudent(StudentDAO studentDAO) {
		//create student obj
		System.out.println("creating student object...");
		Student student1 = new Student("William","Kidd","william@kidd.com");

		//save student obj in db
		System.out.println("creating new student object...");
		studentDAO.save(student1);

		//display id of the saved student obj
		int id1 = student1.getId();
		System.out.println("student is saved! the generated id is: " + id1);

		// retrieve student based on the id (primary key)
		System.out.println("retrieving student with id: " + id1);
		Student retrievedStudent1 = studentDAO.findById(id1);

		//display student object
		System.out.println(retrievedStudent1);

	}

	private void createMultipleStudents(StudentDAO studentDAO) {
		//create multiple student objects
		System.out.println("creating 3 student objects...");
		Student student1 = new Student("Marshall","Teach","marshall@teach.com");
		Student student2 = new Student("Edward","Newgate","edward@newgate.com");
		Student student3 = new Student("Henry","Avery","henry@avery.com");

		//save the student objects
		System.out.println("saving student objects...");
		studentDAO.save(student1);
		studentDAO.save(student2);
		studentDAO.save(student3);

		System.out.println("students are saved!");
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
