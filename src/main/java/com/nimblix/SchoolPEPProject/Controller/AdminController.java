package com.nimblix.SchoolPEPProject.Controller;

import com.nimblix.SchoolPEPProject.Model.Student;
import com.nimblix.SchoolPEPProject.Request.StudentRegistrationRequest;
import com.nimblix.SchoolPEPProject.Response.AdminStudentListResponse;
import com.nimblix.SchoolPEPProject.Service.AdminService;
import com.nimblix.SchoolPEPProject.Response.AdminStudentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/students")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    /**
     * Admin creates a student
     */
    @PostMapping
    public ResponseEntity<AdminStudentResponse> createStudent(
            @RequestBody StudentRegistrationRequest request) {

        AdminStudentResponse response = adminService.createStudent(request);
        return ResponseEntity.ok(response);
    }


    /**
     * Admin gets paginated list of students with optional filters
     */
    @GetMapping
    public ResponseEntity<Page<AdminStudentListResponse>> getStudents(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String studentClass,
            Pageable pageable) {

        Page<AdminStudentListResponse> students =
                adminService.getStudents(name, studentClass, pageable);

        return ResponseEntity.ok(students);
    }

    /**
     * Admin gets student by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable Integer id) {

        Student student = adminService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    /**
     * Admin updates student details
     */
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateStudent(
            @PathVariable Integer id,
            @RequestBody StudentRegistrationRequest request) {

        adminService.updateStudent(id, request);
        return ResponseEntity.ok().build();
    }

    /**
     * Admin deletes student
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Integer id) {

        adminService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
