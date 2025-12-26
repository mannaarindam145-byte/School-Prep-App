package com.nimblix.SchoolPEPProject.Service;

import com.nimblix.SchoolPEPProject.Model.Student;
import com.nimblix.SchoolPEPProject.Request.StudentRegistrationRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    Student registerStudent(StudentRegistrationRequest studentRegistrationRequest);

    Student getStudentListByStudentId(Integer studentId);

    void updateStudentDetails(Integer studentId, StudentRegistrationRequest request);

    void deleteStudent(Integer studentId);

    Page<Student> getStudents(
            String name,
            String studentClass,
            Pageable pageable
    );
}
