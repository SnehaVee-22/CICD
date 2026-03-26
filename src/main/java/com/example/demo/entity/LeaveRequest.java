package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
 
@Entity
public class LeaveRequest {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int leaveId;
 
    private String employeeName;
    private String leaveType;
    private int days;
 
    public int getLeaveId() {
        return leaveId;
    }
 
    public void setLeaveId(int leaveId) {
        this.leaveId = leaveId;
    }
 
    public String getEmployeeName() {
        return employeeName;
    }
 
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
 
    public String getLeaveType() {
        return leaveType;
    }
 
    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }
 
    public int getDays() {
        return days;
    }
 
    public void setDays(int days) {
        this.days = days;
    }
}