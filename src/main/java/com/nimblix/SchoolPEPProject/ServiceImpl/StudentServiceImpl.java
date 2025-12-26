package com.nimblix.SchoolPEPProject.ServiceImpl;

import com.nimblix.SchoolPEPProject.Constants.SchoolConstants;
import com.nimblix.SchoolPEPProject.Model.Student;
import com.nimblix.SchoolPEPProject.Repository.StudentRepository;
import com.nimblix.SchoolPEPProject.Repository.specification.StudentSpecification;
import com.nimblix.SchoolPEPProject.Request.StudentRegistrationRequest;
import com.nimblix.SchoolPEPProject.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final PasswordEncoder passwordEncoder;
    private final StudentRepository studentRepository;

    @Override
    public Student registerStudent(StudentRegistrationRequest request) {

        validatePasswords(request);

        Student student = Student.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .schoolId(request.getSchoolId())
                .status(SchoolConstants.ACTIVE)
                .build();

        return studentRepository.save(student);
    }

    @Override
    public Student getStudentListByStudentId(Integer studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with ID: " + studentId));
    }

    @Override
    public void updateStudentDetails(
            Integer studentId,
            StudentRegistrationRequest request) {

        Student student = getStudentListByStudentId(studentId);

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
        studentRepository.delete(getStudentListByStudentId(studentId));
    }

    @Override
    public Page<Student> getStudents(
            String name,
            String studentClass,
            Pageable pageable) {

        return studentRepository.findAll(
                StudentSpecification.filter(name, studentClass),
                pageable
        );
    }

    /* ================= PRIVATE HELPERS ================= */

    private void validatePasswords(StudentRegistrationRequest request) {
        if (!request.getPassword().equals(request.getReEnterPassword())) {
            throw new IllegalArgumentException("Password and Re-Enter Password do not match!");
        }
    }
}
