package com.njbl.attendance.attendanceLogs;

import com.njbl.attendance.attendanceLogs.entity.DailyGeneratedReport;
import com.njbl.attendance.attendanceLogs.repository.DailyGeneratedReportRepository;
import com.njbl.attendance.user.repository.userRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    private final DailyGeneratedReportRepository reports;
    private final userRepository users;
    private final ZoneId zone;
    private final DailyReportService reportService;

    public DashboardService(DailyGeneratedReportRepository reports, userRepository users, DailyReportService reportService,
                            @Value("${attendance.time-zone:Asia/Dhaka}") String timeZone) {
        this.reports = reports; this.users = users; this.reportService = reportService; this.zone = ZoneId.of(timeZone);
    }

    @Transactional(readOnly = true)
    public DashboardResponse get(LocalDate date, Integer branchId, String department, String position, BigInteger employeeId) {
        LocalDate target = date == null ? LocalDate.now(zone) : date;
        var active = users.findByActiveTrueOrderByIdAsc().stream()
                .filter(employee -> employeeId == null || employeeId.equals(employee.getId()))
                .filter(employee -> branchId == null || branchId.equals(employee.getBranchId()))
                .filter(employee -> department == null || department.equalsIgnoreCase(employee.getDepartment()))
                .filter(employee -> position == null || position.equalsIgnoreCase(employee.getPosition())).toList();
        Map<BigInteger, com.njbl.attendance.user.entiry.BaseUser> byId = active.stream()
                .collect(Collectors.toMap(com.njbl.attendance.user.entiry.BaseUser::getId, Function.identity()));
        List<DailyGeneratedReport> dayReports = reports.findByReportDateBetweenOrderByUserIdAsc(
                Timestamp.valueOf(target.atStartOfDay()), Timestamp.valueOf(target.plusDays(1).atStartOfDay())).stream()
                .filter(report -> byId.containsKey(report.getUserId())).toList();
        if (dayReports.isEmpty()) return new DashboardResponse(target, 0, 0, 0, 0, List.of());
        List<DashboardReport> items = dayReports.stream().map(report -> {
            var dto = reportService.response(report);
            var employee = byId.get(report.getUserId());
            return new DashboardReport(dto.id(), dto.employeeId(), dto.branchId(), dto.reportDate(), dto.present(), dto.firstLog(),
                    dto.lastLog(), dto.lateMinutes(), dto.accessCount(), employee.getEmployeeCode(), employee.getName(), employee.getDepartment(), employee.getPosition());
        }).toList();
        int present = (int) dayReports.stream().filter(report -> Boolean.TRUE.equals(report.getIsPresent())).count();
        int late = (int) dayReports.stream().filter(report -> report.getLateMinutes() != null && report.getLateMinutes() > 0).count();
        double percentage = attendancePercentage(present, active.size());
        return new DashboardResponse(target, percentage, active.size(), present, late, items);
    }

    public record DashboardResponse(LocalDate date, double attendancePercentage, int totalActiveEmployees,
                                    int presentEmployees, int lateEmployees, List<DashboardReport> reports) {}
    public record DashboardReport(BigInteger id, BigInteger employeeId, Integer branchId, LocalDate reportDate, boolean present,
                                  java.time.LocalDateTime firstLog, java.time.LocalDateTime lastLog, int lateMinutes,
                                  int accessCount, String employeeCode, String employeeName, String department, String position) {}
    static double attendancePercentage(int presentEmployees, int totalEmployees) {
        return totalEmployees == 0 ? 0 : presentEmployees * 100.0 / totalEmployees;
    }
}
