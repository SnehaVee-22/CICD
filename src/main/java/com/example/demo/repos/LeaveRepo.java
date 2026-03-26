package com.example.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.LeaveRequest;

public interface LeaveRepo extends JpaRepository<LeaveRequest, Integer> {

}
