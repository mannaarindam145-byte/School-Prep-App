package com.nimblix.SchoolPEPProject.Service;

package com.school.teacherdashboard.service;

import com.school.teacherdashboard.model.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    public Teacher getTeacher(Long id) {
        return new Teacher(
                id,
                "Mrs. Priya Sharma",
                "Mathematics",
                "Senior Teacher",
                240
        );
    }

    public DashboardSummary getDashboardSummary(Long teacherId) {
        return new DashboardSummary(
                6,
                91,
                95,
                12
        );
    }

    public List<Schedule> getTodaySchedule(Long teacherId) {
        return List.of(
                new Schedule("Class 10-A", "Quadratic Equations", "9:00 AM - 10:00 AM", "Completed"),
                new Schedule("Class 9-B", "Algebra Basics", "10:30 AM - 11:30 AM", "Current"),
                new Schedule("Class 8-A", "Linear Equations", "12:00 PM - 1:00 PM", "Upcoming")
        );
    }
}

//public interface TeacherService {
//
//    private int totalClasses;
//    private int studentsPresent;
//    private int totalStudents;
//    private int pendingReviews;
//
//    public DashboardSummary(int totalClasses, int studentsPresent, int totalStudents, int pendingReviews) {
//        this.totalClasses = totalClasses;
//        this.studentsPresent = studentsPresent;
//        this.totalStudents = totalStudents;
//        this.pendingReviews = pendingReviews;
//    }
//
//    public int getTotalClasses() { return totalClasses; }
//    public int getStudentsPresent() { return studentsPresent; }
//    public int getTotalStudents() { return totalStudents; }
//    public int getPendingReviews() { return pendingReviews; }
//}
//}
