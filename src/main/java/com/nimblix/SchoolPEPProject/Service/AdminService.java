package com.nimblix.SchoolPEPProject.Service;

import com.nimblix.SchoolPEPProject.Model.Student;
import com.nimblix.SchoolPEPProject.Request.StudentRegistrationRequest;
import com.nimblix.SchoolPEPProject.Response.AdminStudentResponse;
import com.nimblix.SchoolPEPProject.Response.AdminStudentListResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminService {

    AdminStudentResponse createStudent(StudentRegistrationRequest request);

    Page<AdminStudentListResponse> getStudents(
            String name,
            String studentClass,
            Pageable pageable
    );

    Student getStudentById(Integer studentId);

    void updateStudent(Integer studentId, StudentRegistrationRequest request);

    void deleteStudent(Integer studentId);
}
