package com.njbl.attendance.attendanceLogs;

import com.njbl.attendance.attendanceLogs.entity.DailyGeneratedReport;
import com.njbl.attendance.attendanceLogs.entity.logData;
import com.njbl.attendance.attendanceLogs.repository.DailyGeneratedReportRepository;
import com.njbl.attendance.attendanceLogs.repository.LogDataRepository;
import com.njbl.attendance.user.entiry.BaseUser;
import com.njbl.attendance.user.repository.userRepository;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class DailyReportServiceTest {
    @Test
    void calculatesLateMinutesAndAccessCount() {
        assertEquals(0, DailyReportService.calculateLateMinutes(LocalTime.of(9, 0), LocalTime.of(8, 55)));
        assertEquals(17, DailyReportService.calculateLateMinutes(LocalTime.of(9, 0), LocalTime.of(9, 17)));
        assertEquals(0, DailyReportService.calculateAccessCount(0));
        assertEquals(0, DailyReportService.calculateAccessCount(1));
        assertEquals(2, DailyReportService.calculateAccessCount(3));
    }

    @Test
    void generatesReportsForEmployeesWithAndWithoutLogs() {
        userRepository users = mock(userRepository.class);
        LogDataRepository logs = mock(LogDataRepository.class);
        DailyGeneratedReportRepository reports = mock(DailyGeneratedReportRepository.class);
        BaseUser present = employee(1); BaseUser absent = employee(2);
        when(users.findByActiveTrueOrderByIdAsc()).thenReturn(List.of(present, absent));
        LocalDate date = LocalDate.of(2026, 12, 23);
        logData first = log(1, date.atTime(9, 10)); logData second = log(1, date.atTime(17, 0));
        when(logs.findByOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(any(), any())).thenReturn(List.of(first, second));
        when(reports.findByUserIdAndReportDate(any(), any())).thenReturn(Optional.empty());
        when(reports.save(any())).thenAnswer(call -> call.getArgument(0));

        new DailyReportService(users, logs, reports, "Asia/Dhaka", LocalTime.of(9, 0)).generate(date);

        var saved = org.mockito.ArgumentCaptor.forClass(DailyGeneratedReport.class);
        verify(reports, times(2)).save(saved.capture());
        DailyGeneratedReport presentReport = saved.getAllValues().get(0);
        DailyGeneratedReport absentReport = saved.getAllValues().get(1);
        assertTrue(presentReport.getIsPresent()); assertEquals(10, presentReport.getLateMinutes()); assertEquals(1, presentReport.getAccessCount());
        assertEquals(first.getOccurredAt(), presentReport.getFirstLog()); assertEquals(second.getOccurredAt(), presentReport.getLastLog());
        assertFalse(absentReport.getIsPresent()); assertNull(absentReport.getFirstLog()); assertNull(absentReport.getLastLog());
        assertEquals(0, absentReport.getLateMinutes()); assertEquals(0, absentReport.getAccessCount());
    }

    @Test
    void reusesExistingReportForSameEmployeeAndDate() {
        userRepository users = mock(userRepository.class);
        LogDataRepository logs = mock(LogDataRepository.class);
        DailyGeneratedReportRepository reports = mock(DailyGeneratedReportRepository.class);
        BaseUser employee = employee(7); when(users.findByActiveTrueOrderByIdAsc()).thenReturn(List.of(employee));
        when(logs.findByOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(any(), any())).thenReturn(List.of());
        DailyGeneratedReport existing = new DailyGeneratedReport(); existing.setId(BigInteger.TEN);
        when(reports.findByUserIdAndReportDate(any(), any())).thenReturn(Optional.of(existing));
        when(reports.save(any())).thenAnswer(call -> call.getArgument(0));
        DailyReportService service = new DailyReportService(users, logs, reports, "Asia/Dhaka", LocalTime.of(9, 0));

        service.generate(LocalDate.of(2026, 12, 23)); service.generate(LocalDate.of(2026, 12, 23));

        verify(reports, times(2)).save(same(existing));
    }

    @Test
    void calculatesAttendancePercentageWithoutDivisionByZero() {
        assertEquals(50.0, DashboardService.attendancePercentage(1, 2));
        assertEquals(0.0, DashboardService.attendancePercentage(0, 0));
    }

    private BaseUser employee(long id) {
        BaseUser employee = new BaseUser(); employee.setId(BigInteger.valueOf(id)); employee.setBranchId(0); employee.setActive(true); return employee;
    }
    private logData log(long employeeId, java.time.LocalDateTime when) {
        logData log = new logData(); log.setUserId(BigInteger.valueOf(employeeId)); log.setOccurredAt(Timestamp.valueOf(when)); return log;
    }
}
