package com.njbl.attendance.attendanceLogs.repository;

import com.njbl.attendance.attendanceLogs.entity.logData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.List;

public interface LogDataRepository extends JpaRepository<logData, BigInteger> {
    List<logData> findByOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(Timestamp start, Timestamp end);
    List<logData> findByUserIdAndOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(BigInteger userId, Timestamp start, Timestamp end);
    List<logData> findByBranchIdAndOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(Integer branchId, Timestamp start, Timestamp end);
}
