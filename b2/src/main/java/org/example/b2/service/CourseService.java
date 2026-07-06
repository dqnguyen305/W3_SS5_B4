package org.example.b2.service;

import org.example.b2.dto.*;
import org.example.b2.model.Course;
import org.example.b2.model.CourseStatus; // <-- THÊM IMPORT ENUM STATUS
import org.example.b2.model.Instructor;
import org.example.b2.repository.CourseRepository;
import org.example.b2.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public void createCourse(CourseCreateRequest req) {
        Instructor instructor = instructorRepository.findById(req.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + req.getInstructorId()));

        Course course = new Course();
        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);
        course.setEnrollments(new ArrayList<>());

        courseRepository.save(course);
    }

    public void updateCourse(Long id, CourseUpdateRequest req) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với ID: " + id));

        Instructor instructor = instructorRepository.findById(req.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + req.getInstructorId()));

        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);

        courseRepository.save(course);
    }

    @Transactional(readOnly = true)
    public PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {
        if (page < 0) page = 0;
        if (sortBy == null || sortBy.trim().isEmpty()) sortBy = "id";

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<Course> coursePage = courseRepository.findAll(pageable);

        List<CourseResponse> courseResponses = coursePage.getContent().stream()
                .map(course -> CourseResponse.builder()
                        .id(course.getId())
                        .title(course.getTitle())
                        .status(course.getStatus())
                        .instructorId(course.getInstructor().getId())
                        .instructorName(course.getInstructor().getName())
                        .build())
                .toList();

        return PageResponse.<CourseResponse>builder()
                .items(courseResponses)
                .page(coursePage.getNumber())
                .size(coursePage.getSize())
                .totalItems(coursePage.getTotalElements())
                .totalPages(coursePage.getTotalPages())
                .isLast(coursePage.isLast())
                .build();
    }

    // ==================== BÀI 4: SERVICE TỐI ƯU HIỆU NĂNG VỚI PROJECTION ====================
    @Transactional(readOnly = true)
    public PageResponse<CourseResponseV2> getProjectedCoursesByStatus(
            int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {

        if (page < 0) page = 0;
        if (sortBy == null || sortBy.trim().isEmpty()) sortBy = "id";

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        // Gọi trực tiếp hàm Projection từ Repository, nhận về thẳng Page DTO
        Page<CourseResponseV2> coursePage = courseRepository.findProjectedByStatus(status, pageable);

        // Đóng gói thông tin metadata vào PageResponse, đưa danh sách items (.getContent()) trực tiếp vào
        return PageResponse.<CourseResponseV2>builder()
                .items(coursePage.getContent())
                .page(coursePage.getNumber())
                .size(coursePage.getSize())
                .totalItems(coursePage.getTotalElements())
                .totalPages(coursePage.getTotalPages())
                .isLast(coursePage.isLast())
                .build();
    }
}