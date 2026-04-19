package student_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import student_management.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // 🔍 Search + Pagination
    Page<Student> findByNameContainingIgnoreCase(String keyword, Pageable pageable);
}