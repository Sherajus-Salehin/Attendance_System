package com.njbl.attendance.attendanceLogs;

import com.njbl.attendance.attendanceLogs.entity.DailyGeneratedReport;
import com.njbl.attendance.attendanceLogs.entity.logData;
import com.njbl.attendance.attendanceLogs.repository.DailyGeneratedReportRepository;
import com.njbl.attendance.attendanceLogs.repository.LogDataRepository;
import com.njbl.attendance.user.entiry.BaseUser;
import com.njbl.attendance.user.repository.userRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import static com.njbl.attendance.attendanceLogs.AttendanceDtos.*;

@Service
public class DailyReportService {
    private final userRepository users;
    private final LogDataRepository logs;
    private final DailyGeneratedReportRepository reports;
    private final ZoneId zone;
    private final LocalTime officeStart;

    public DailyReportService(userRepository users, LogDataRepository logs, DailyGeneratedReportRepository reports,
                              @Value("${attendance.time-zone:Asia/Dhaka}") String timeZone,
                              @Value("${attendance.office-start-time:09:00}") LocalTime officeStart) {
        this.users = users; this.logs = logs; this.reports = reports; this.zone = ZoneId.of(timeZone); this.officeStart = officeStart;
    }

    @Transactional
    public ReportGenerationResponse generate(LocalDate date) {
        LocalDate target = date == null ? LocalDate.now(zone) : date;
        Timestamp start = Timestamp.valueOf(target.atStartOfDay());
        Timestamp end = Timestamp.valueOf(target.plusDays(1).atStartOfDay());
        List<logData> dayLogs = logs.findByOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(start, end);
        int count = 0;
        Date reportDate = start;
        for (BaseUser employee : users.findByActiveTrueOrderByIdAsc()) {
            List<logData> employeeLogs = dayLogs.stream().filter(log -> employee.getId().equals(log.getUserId())).toList();
            DailyGeneratedReport report = reports.findByUserIdAndReportDate(employee.getId(), reportDate).orElseGet(DailyGeneratedReport::new);
            report.setUserId(employee.getId()); report.setBranchId(employee.getBranchId() == null ? null : BigInteger.valueOf(employee.getBranchId())); report.setReportDate(reportDate);
            report.setIsPresent(!employeeLogs.isEmpty()); report.setFirstLog(employeeLogs.isEmpty() ? null : employeeLogs.get(0).getOccurredAt());
            report.setLastLog(employeeLogs.isEmpty() ? null : employeeLogs.get(employeeLogs.size() - 1).getOccurredAt());
            report.setLateMinutes(employeeLogs.isEmpty() ? 0 : calculateLateMinutes(officeStart, employeeLogs.get(0).getOccurredAt().toLocalDateTime().toLocalTime()));
            report.setAccessCount(calculateAccessCount(employeeLogs.size())); report.setGeneratedAt(Timestamp.valueOf(java.time.LocalDateTime.now(zone)));
            reports.save(report); count++;
        }
        return new ReportGenerationResponse(target, count);
    }

    @Scheduled(cron = "${attendance.report-cron:0 30 18 * * *}", zone = "${attendance.time-zone:Asia/Dhaka}")
    @Transactional
    public void scheduledGeneration() { generate(LocalDate.now(zone)); }

    @Transactional(readOnly = true)
    public List<ReportResponse> forDate(LocalDate date) {
        LocalDate target = date == null ? LocalDate.now(zone) : date;
        List<DailyGeneratedReport> found = reports.findByReportDateBetweenOrderByUserIdAsc(Timestamp.valueOf(target.atStartOfDay()), Timestamp.valueOf(target.plusDays(1).atStartOfDay()));
        return found.stream().map(this::response).toList();
    }

    public ReportResponse response(DailyGeneratedReport report) {
        return new ReportResponse(report.getId(), report.getUserId(), report.getBranchId() == null ? null : report.getBranchId().intValue(),
                new Timestamp(report.getReportDate().getTime()).toLocalDateTime().toLocalDate(), Boolean.TRUE.equals(report.getIsPresent()),
                report.getFirstLog() == null ? null : report.getFirstLog().toLocalDateTime(),
                report.getLastLog() == null ? null : report.getLastLog().toLocalDateTime(),
                report.getLateMinutes() == null ? 0 : report.getLateMinutes(), report.getAccessCount() == null ? 0 : report.getAccessCount());
    }

    static int calculateLateMinutes(LocalTime officeStart, LocalTime firstLog) {
        return Math.max(0, (int) java.time.Duration.between(officeStart, firstLog).toMinutes());
    }

    static int calculateAccessCount(int totalLogs) { return Math.max(0, totalLogs - 1); }
}
