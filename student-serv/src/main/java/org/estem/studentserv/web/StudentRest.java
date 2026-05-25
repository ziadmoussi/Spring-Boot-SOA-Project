package org.estem.studentserv.web;

import lombok.AllArgsConstructor;
import org.estem.studentserv.entities.Student;
import org.estem.studentserv.repositories.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class StudentRest {

    StudentRepository studentRepository;

    @GetMapping("/all")
    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    @PostMapping("/add")
    public List<Student> addStudent(@RequestBody Student std) {
        studentRepository.save(std);
        return studentRepository.findAll();
    }

    @DeleteMapping("/delete/{id}")
    public List<Student> deleteStudent(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return studentRepository.findAll();
    }

    @PatchMapping("/update/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student std) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (std.getFirstNameStudent() != null) {
            existingStudent.setFirstNameStudent(std.getFirstNameStudent());
        }

        if (std.getLastNameStudent() != null) {
            existingStudent.setLastNameStudent(std.getLastNameStudent());
        }

        if (std.getAgeStudent() != 0) {
            existingStudent.setAgeStudent(std.getAgeStudent());
        }

        return studentRepository.save(existingStudent);
    }
}