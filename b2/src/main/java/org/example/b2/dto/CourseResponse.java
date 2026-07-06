package org.example.b2.dto;

import org.example.b2.model.CourseStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponse {
    private Long id;
    private String title;
    private CourseStatus status;
    private Long instructorId;
    private String instructorName; // Lấy phẳng thông tin ra thay vì bê nguyên cả Object Instructor vào
}