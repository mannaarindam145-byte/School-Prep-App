package com.school.teacherdashboard.model;

public class DashboardSummary {

    private int totalClasses;
    private int studentsPresent;
    private int totalStudents;
    private int pendingReviews;

    public DashboardSummary(int totalClasses, int studentsPresent, int totalStudents, int pendingReviews) {
        this.totalClasses = totalClasses;
        this.studentsPresent = studentsPresent;
        this.totalStudents = totalStudents;
        this.pendingReviews = pendingReviews;
    }

    public int getTotalClasses() { return totalClasses; }
    public int getStudentsPresent() { return studentsPresent; }
    public int getTotalStudents() { return totalStudents; }
    public int getPendingReviews() { return pendingReviews; }
}
