package org.example.b2.dto;

import org.example.b2.model.CourseStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponseV2 {
    private Long id;
    private String title;
    private CourseStatus status;
}