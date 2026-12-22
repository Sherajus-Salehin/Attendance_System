package com.njbl.attendance.attendanceLogs.repository;

import com.njbl.attendance.attendanceLogs.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.List;
import com.njbl.attendance.basic.enums.RequestStatus;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, BigInteger> {
    List<LeaveRequest> findByUserIdOrderByCreatedAtDesc(BigInteger userId);
    List<LeaveRequest> findBySratusOrderByCreatedAtAsc(RequestStatus status);
}
