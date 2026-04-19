package student_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import student_management.entity.Student;
import student_management.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Home page with pagination + search
    @GetMapping("/")
    public String viewHomePage(
            Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String keyword
    ) {

        Page<Student> studentPage = studentService.getStudentsPaginated(page, keyword);

        model.addAttribute("listStudents", studentPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", studentPage.getTotalPages());
        model.addAttribute("keyword", keyword);

        return "index";
    }

    // Show form to add student
    @GetMapping("/showNewStudentForm")
    public String showNewStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "new_student";
    }

    // Save student (Add + Update + Validation + Messages)
    @PostMapping("/saveStudent")
    public String saveStudent(
            @Valid @ModelAttribute("student") Student student,
            BindingResult result
    ) {

        if (result.hasErrors()) {
            return "new_student";
        }

        boolean isUpdate = (student.getId() != null);

        studentService.saveStudent(student);

        if (isUpdate) {
            return "redirect:/?updated";
        } else {
            return "redirect:/?saved";
        }
    }

    // Delete student
    @GetMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/";
    }

    // Show form for update
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        return "new_student";
    }
}