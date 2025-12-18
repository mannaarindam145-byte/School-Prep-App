package com.nimblix.SchoolPEPProject.Model;

public class Teacher {
    private Long id;
    private String name;
    private String department;
    private String designation;
    private int totalStudents;

    public Teacher(Long id, String name, String department, String designation, int totalStudents) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.totalStudents = totalStudents;

    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public int getTotalStudents() { return totalStudents; }
}
}
