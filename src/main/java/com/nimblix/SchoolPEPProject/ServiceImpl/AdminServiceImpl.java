package com.nimblix.SchoolPEPProject.ServiceImpl;

import com.nimblix.SchoolPEPProject.Constants.SchoolConstants;
import com.nimblix.SchoolPEPProject.Model.Student;
import com.nimblix.SchoolPEPProject.Repository.StudentRepository;
import com.nimblix.SchoolPEPProject.Repository.specification.StudentSpecification;
import com.nimblix.SchoolPEPProject.Request.StudentRegistrationRequest;
import com.nimblix.SchoolPEPProject.Response.AdminStudentListResponse;
import com.nimblix.SchoolPEPProject.Service.AdminService;
import com.nimblix.SchoolPEPProject.Response.AdminStudentResponse;


import org.springframework.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

//    @Override
//    public void createStudent(StudentRegistrationRequest request) {
//
//        validatePasswords(request);
//
//        Student student = Student.builder()
//                .fullName(request.getFullName())
//                .email(request.getEmail())
//                .password(passwordEncoder.encode(request.getPassword()))
//                .schoolId(request.getSchoolId())
//                .status(SchoolConstants.ACTIVE)
//                .build();
//
//        studentRepository.save(student);
//    }
@Override
public AdminStudentResponse createStudent(StudentRegistrationRequest request) {

    validatePasswords(request);

    Student student = Student.builder()
            .fullName(request.getFullName())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .schoolId(request.getSchoolId())
            .status(SchoolConstants.ACTIVE)
            .build();

    Student savedStudent = studentRepository.save(student);

    return new AdminStudentResponse(
            savedStudent.getId(),
            savedStudent.getFullName(),
            savedStudent.getEmail(),
            savedStudent.getSchoolId(),
            savedStudent.getStatus()
    );
}


    @Override
    public Page<AdminStudentListResponse> getStudents(
            String name,
            String studentClass,
            Pageable pageable) {

        return studentRepository
                .findAll(
                        StudentSpecification.filter(name, studentClass),
                        pageable
                )
                .map(this::mapToResponse);
    }

    @Override
    public Student getStudentById(Integer studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
    }

    @Override
    public void updateStudent(Integer studentId,
                              StudentRegistrationRequest request) {

        Student student = getStudentById(studentId);

        Optional.ofNullable(request.getFullName())
                .filter(StringUtils::hasText)
                .ifPresent(student::setFullName);

        Optional.ofNullable(request.getEmail())
                .filter(StringUtils::hasText)
                .ifPresent(student::setEmail);

        if (StringUtils.hasText(request.getPassword())) {
            validatePasswords(request);
            student.setPassword(
                    passwordEncoder.encode(request.getPassword())
            );
        }

        Optional.ofNullable(request.getSchoolId())
                .ifPresent(student::setSchoolId);

        studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Integer studentId) {
        studentRepository.delete(getStudentById(studentId));
    }

    /* ================== PRIVATE HELPERS ================== */

    private void validatePasswords(StudentRegistrationRequest request) {
        if (!request.getPassword().equals(request.getReEnterPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }
    }

    private AdminStudentListResponse mapToResponse(Student student) {
        return new AdminStudentListResponse(
                student.getId(),
                student.getFullName(),
                student.getStudentClass(),
                student.getSection(),
                student.getRollNumber(),
                student.getAttendancePercentage(),
                enumToString(student.getFeeStatus()),
                enumToString(student.getPerformanceLevel()),
                enumToString(student.getTransportMode()),
                student.getBusNumber()
        );
    }

    private String enumToString(Enum<?> value) {
        return value != null ? value.name() : null;
    }
}
