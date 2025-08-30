package com.phoenix.spring_jdbc_demo;

import com.phoenix.spring_jdbc_demo.model.Student;
import com.phoenix.spring_jdbc_demo.repository.StudentRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJdbcDemoApplication {

	public static void main(String[] args) {

       ApplicationContext context = SpringApplication.run(SpringJdbcDemoApplication.class, args);

        Student std1 = context.getBean(Student.class);
        std1.setId(3);
        std1.setName("root");
        std1.setDepartment("Engineering");

        StudentRepository stdRepo = context.getBean(StudentRepository.class);
//        stdRepo.createStudent(std1);

        System.out.println(stdRepo.getStudents());
	}

}
