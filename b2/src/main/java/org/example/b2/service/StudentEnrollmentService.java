package org.example.b2.service;

import org.example.b2.model.Course;
import org.example.b2.model.Student;
import org.example.b2.model.StudentEnrollment;
import org.example.b2.repository.CourseRepository;
import org.example.b2.repository.StudentEnrollmentRepository;
import org.example.b2.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentEnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository studentEnrollmentRepository;

    @Autowired
    public StudentEnrollmentService(StudentRepository studentRepository,
                                    CourseRepository courseRepository,
                                    StudentEnrollmentRepository studentEnrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studentEnrollmentRepository = studentEnrollmentRepository;
    }

    public void enrollStudent(Long studentId, Long courseId) {
        // 1. Tìm Student từ Repo
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên với ID: " + studentId));

        // 2. Tìm Course từ Repo
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với ID: " + courseId));

        // 3. Khởi tạo đối tượng trung gian StudentEnrollment
        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        // 4. Lưu vào cơ sở dữ liệu
        studentEnrollmentRepository.save(enrollment);
    }
}