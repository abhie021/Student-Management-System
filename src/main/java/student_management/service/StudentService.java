package student_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import student_management.entity.Student;
import student_management.repository.StudentRepository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Save student (Add + Update)
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get all students (basic)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Delete student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // 🔥 NEW: Pagination + Search
    public Page<Student> getStudentsPaginated(int page, String keyword) {

        Pageable pageable = PageRequest.of(page, 5); // 5 records per page

        if (keyword != null && !keyword.isEmpty()) {
            return studentRepository.findByNameContainingIgnoreCase(keyword, pageable);
        }

        return studentRepository.findAll(pageable);
    }
}