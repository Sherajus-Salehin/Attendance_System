package com.njbl.attendance.attendanceLogs.repository;

import com.njbl.attendance.attendanceLogs.entity.ManualAttendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.List;
import com.njbl.attendance.basic.enums.RequestStatus;

public interface ManualAttendanceRepository extends JpaRepository<ManualAttendance, BigInteger> {
    List<ManualAttendance> findByUserIdOrderByCreatedAtDesc(BigInteger userId);
    List<ManualAttendance> findByStatusOrderByCreatedAtAsc(RequestStatus status);
}
