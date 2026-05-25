package org.estem.studentserv.repositories;

import org.estem.studentserv.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Long> {
    List<Student> findByFirstNameStudent(String firstNameStudent);
}
