package org.example.b2.repository;

import org.example.b2.dto.CourseResponseV2;
import org.example.b2.model.Course;
import org.example.b2.model.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Viết JPQL lọc Course theo trạng thái status và giữ nguyên tham số Pageable
    @Query("SELECT c FROM Course c WHERE c.status = :status")
    Page<Course> findAllByStatus(@Param("status") CourseStatus status, Pageable pageable);

    @Query("SELECT new org.example.b2.dto.CourseResponseV2(c.id, c.title, c.status) " +
            "FROM Course c WHERE c.status = :status")
    Page<CourseResponseV2> findProjectedByStatus(@Param("status") CourseStatus status, Pageable pageable);
}