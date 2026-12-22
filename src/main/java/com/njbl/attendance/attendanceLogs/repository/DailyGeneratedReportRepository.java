package com.njbl.attendance.attendanceLogs.repository;

import com.njbl.attendance.attendanceLogs.entity.DailyGeneratedReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

public interface DailyGeneratedReportRepository extends JpaRepository<DailyGeneratedReport, BigInteger> {
    java.util.Optional<DailyGeneratedReport> findByUserIdAndReportDate(BigInteger userId, Date reportDate);
    List<DailyGeneratedReport> findByReportDateBetweenOrderByUserIdAsc(Date start, Date end);
}
