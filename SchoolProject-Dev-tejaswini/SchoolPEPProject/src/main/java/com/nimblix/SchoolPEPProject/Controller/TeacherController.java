package com.nimblix.SchoolPEPProject.Controller;

import com.school.teacherdashboard.model.*;
import com.school.teacherdashboard.service.TeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin

public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping("/teacher/{id}")
    public Teacher getTeacher(@PathVariable Long id) {
        return teacherService.getTeacher(id);
    }

    @GetMapping("/dashboard/{teacherId}")
    public DashboardSummary getDashboard(@PathVariable Long teacherId) {
        return teacherService.getDashboardSummary(teacherId);
    }

    @GetMapping("/schedule/{teacherId}")
    public List<Schedule> getSchedule(@PathVariable Long teacherId) {
        return teacherService.getTodaySchedule(teacherId);
    }
}
