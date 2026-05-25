package org.estem.studentserv;

import org.estem.studentserv.entities.Student;
import org.estem.studentserv.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentServApplication implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    public static void main(String[] args) {
        SpringApplication.run(StudentServApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // studentRepository.save(new Student(null, "Owen", "Owen", 22.0));
        // studentRepository.save(new Student(null, "aaa", "bbb", 22.0));

        studentRepository.findAll().forEach(System.out::println);

        // studentRepository.deleteById(4L);
        studentRepository.findByFirstNameStudent("Owen").forEach(System.out::println);
    }
}