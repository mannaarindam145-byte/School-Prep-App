package com.nimblix.SchoolPEPProject.Response;

public record AdminStudentListResponse(
        Integer id,
        String fullName,
        String studentClass,
        String section,
        String rollNumber,
        Integer attendancePercentage,
        String feeStatus,
        String performanceLevel,
        String transportMode,
        String busNumber
) {}

