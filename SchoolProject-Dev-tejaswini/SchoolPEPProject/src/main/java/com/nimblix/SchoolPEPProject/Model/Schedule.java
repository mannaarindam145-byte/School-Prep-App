package com.school.teacherdashboard.model;

public class Schedule {

    private String className;
    private String subject;
    private String time;
    private String status;

    public Schedule(String className, String subject, String time, String status) {
        this.className = className;
        this.subject = subject;
        this.time = time;
        this.status = status;
    }

    public String getClassName() { return className; }
    public String getSubject() { return subject; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
}
