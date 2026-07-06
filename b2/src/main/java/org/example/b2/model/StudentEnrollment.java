package org.example.b2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "student_enrollments") // Chuẩn hóa Naming Convention số nhiều, snake_case
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentEnrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Thay thế Long studentId bằng @ManyToOne tới Student
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false) // Khóa ngoại có hậu tố _id
    private Student student;

    // Thay thế Long courseId bằng @ManyToOne tới Course
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)   // Khóa ngoại có hậu tố _id
    private Course course;
}