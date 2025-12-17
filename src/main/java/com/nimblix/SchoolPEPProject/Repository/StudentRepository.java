package com.nimblix.SchoolPEPProject.Repository;

import com.nimblix.SchoolPEPProject.Model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // Get all active students (pagination)
    Page<Student> findByStatus(String status, Pageable pageable);

    // Search by student name
    Page<Student> findByFullNameContainingIgnoreCaseAndStatus(
            String fullName,
            String status,
            Pageable pageable
    );

    // Filter by class
    Page<Student> findByStudentClassAndStatus(
            String studentClass,
            String status,
            Pageable pageable
    );

    // Search + filter (name + class)
    Page<Student> findByFullNameContainingIgnoreCaseAndStudentClassAndStatus(
            String fullName,
            String studentClass,
            String status,
            Pageable pageable
    );
}
