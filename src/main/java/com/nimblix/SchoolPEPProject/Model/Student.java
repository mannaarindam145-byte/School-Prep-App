package com.nimblix.SchoolPEPProject.Model;

import com.nimblix.SchoolPEPProject.Util.SchoolUtil;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import com.nimblix.SchoolPEPProject.Model.PerformanceLevel;
import com.nimblix.SchoolPEPProject.Model.FeeStatus;
import com.nimblix.SchoolPEPProject.Model.TransportMode;



@Entity(name = "student")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "schoolId")
    private Integer schoolId;

    @Column(name = "status")
    private String status;

    // Academic Info
    @Column(name = "student_class")
    private String studentClass;

    @Column(name = "section")
    private String section;

    @Column(name = "roll_number")
    private String rollNumber;

    // Attendance & Performance
    @Column(name = "attendance_percentage")
    private Integer attendancePercentage;

    @Enumerated(EnumType.STRING)
    @Column(name = "performance_level")
    private PerformanceLevel performanceLevel;

    // Fees
    @Enumerated(EnumType.STRING)
    @Column(name = "fee_status")
    private FeeStatus feeStatus;

    // Transport
    @Enumerated(EnumType.STRING)
    @Column(name = "transport_mode")
    private TransportMode transportMode;

    @Column(name = "bus_number")
    private String busNumber;


    @Column(name = "created_time")
//    private String createdTime;
    private LocalDateTime createdTime;


    @Column(name = "updated_time")
//    private String updatedTime;
    private LocalDateTime updatedTime;


//    @PrePersist
//    protected void onCreate(){
//        createdTime= SchoolUtil.changeCurrentTimeToLocalDateFromGmtToISTInString();
//        updatedTime= SchoolUtil.changeCurrentTimeToLocalDateFromGmtToISTInString();
//
//    }
//
//    @PreUpdate
//    protected void onUpdate(){
//        this.updatedTime= SchoolUtil.changeCurrentTimeToLocalDateFromGmtToISTInString();
//
//
//    }

    @PrePersist
    protected void onCreate() {
        this.createdTime = LocalDateTime.now();
        this.updatedTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedTime = LocalDateTime.now();
    }

}
