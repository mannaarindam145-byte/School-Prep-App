package com.nimblix.SchoolPEPProject.Service;

import com.nimblix.SchoolPEPProject.Model.Student;
import com.nimblix.SchoolPEPProject.Request.StudentRegistrationRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@Service
public interface StudentService {

    ResponseEntity<?> registerStudent(StudentRegistrationRequest studentRegistrationRequest);

    Student getStudentListByStudentId(Integer studentId);

    void deleteStudent(Integer studentId);

    void updateStudentDetails(Integer studentId, StudentRegistrationRequest request);

    Page<Student> getStudents(
            String name,
            String studentClass,
            Pageable pageable
    );
}
