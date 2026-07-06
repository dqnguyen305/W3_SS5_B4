package org.example.b2.model;

import jakarta.persistence.*;

@Entity
@Table(name = "enrollments")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "course_id", nullable = false)
    private Long courseId;

    @Column(name = "instructor_id", nullable = false)
    private Long instructorId;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    // Constructor không tham số (Bắt buộc phải có đối với JPA Entity)
    public Enrollment() {}

    // Constructor đầy đủ tham số
    public Enrollment(Long id, Long courseId, Long instructorId, String studentName) {
        this.id = id;
        this.courseId = courseId;
        this.instructorId = instructorId;
        this.studentName = studentName;
    }

    // Getter và Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public Long getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(Long instructorId) {
        this.instructorId = instructorId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
}