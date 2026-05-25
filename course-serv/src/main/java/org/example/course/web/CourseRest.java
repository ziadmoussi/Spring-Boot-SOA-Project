package org.example.course.web;

import lombok.RequiredArgsConstructor;
import org.example.course.entities.Course;
import org.example.course.repositories.CourseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseRest {

    private final CourseRepository courseRepository;

    // CREATE
    @PostMapping
    public Course saveCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    // READ ALL
    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable String id) {
        return courseRepository.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable String id,
                               @RequestBody Course course) {
        course.setIdCourse(id);
        return courseRepository.save(course);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable String id) {
        courseRepository.deleteById(id);
    }
}