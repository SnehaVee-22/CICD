package com.example.demo.controller;
 
import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.example.demo.entity.LeaveRequest;
import com.example.demo.repos.LeaveRepo;
 
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/leave")
public class LeaveController {
 
    @Autowired
    private LeaveRepo leaveRepo;
 
    @PostMapping
    public LeaveRequest addLeave(@RequestBody LeaveRequest leaveRequest) {
        return leaveRepo.save(leaveRequest);
    }
 
    @GetMapping
    public List<LeaveRequest> getAllLeaves() {
        return leaveRepo.findAll();
    }
 
    @GetMapping("/{id}")
    public Optional<LeaveRequest> getLeaveById(@PathVariable int id) {
        return leaveRepo.findById(id);
    }
 
    @PutMapping("/{id}")
    public LeaveRequest updateLeave(@PathVariable int id, @RequestBody LeaveRequest leaveDetails) {
        LeaveRequest leave = leaveRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found with id: " + id));
 
        leave.setEmployeeName(leaveDetails.getEmployeeName());
        leave.setLeaveType(leaveDetails.getLeaveType());
        leave.setDays(leaveDetails.getDays());
 
        return leaveRepo.save(leave);
    }
 
    @DeleteMapping("/{id}")
    public String deleteLeave(@PathVariable int id) {
        LeaveRequest leave = leaveRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found with id: " + id));
 
        leaveRepo.delete(leave);
        return "Leave request deleted successfully with id: " + id;
    }
}