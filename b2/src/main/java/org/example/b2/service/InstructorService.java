package org.example.b2.service;

import org.example.b2.dto.InstructorCreateRequest;
import org.example.b2.model.Instructor;
import org.example.b2.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    // Sử dụng Constructor Injection để inject repository (khuyên dùng hơn @Autowired trên biến)
    @Autowired
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    // 1. Tìm giảng viên theo ID sử dụng cơ chế Optional của JPA
    public Instructor findInstructorById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + id));
    }

    // 2. Lấy danh sách tất cả giảng viên bằng findAll() có sẵn
    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    // 3. Tạo mới giảng viên từ DTO request nhận từ Controller
    public Instructor createInstructor(InstructorCreateRequest req) {
        Instructor instructor = new Instructor();
        instructor.setName(req.getName());
        instructor.setEmail(req.getEmail());

        // Vì quan hệ 1-N mới cấu hình ở bài trước, ta khởi tạo List rỗng cho courses để tránh NullPointerException
        instructor.setCourses(new ArrayList<>());

        // JPA tự hiểu: Đối tượng truyền vào hàm save() không có ID (id = null) -> Thực hiện lệnh INSERT tạo mới
        return instructorRepository.save(instructor);
    }
}