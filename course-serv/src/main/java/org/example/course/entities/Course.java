package org.example.course.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "COURSE")
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Course {
    @Id
    private String idCourse;
    private String desCourse;
    private int vhCourse;
    private int coefCourse;
}