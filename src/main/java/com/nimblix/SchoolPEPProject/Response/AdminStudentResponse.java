package com.nimblix.SchoolPEPProject.Response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminStudentResponse {

    private Integer id;
    private String fullName;
    private String email;
    private Integer schoolId;
    private String status;
}
