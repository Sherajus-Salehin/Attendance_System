package com.njbl.attendance.attendanceLogs;

import com.njbl.attendance.basic.enums.Source;
import jakarta.validation.constraints.NotNull;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class AttendanceDtos {
    private AttendanceDtos() {}
    public record LogRequest(@NotNull BigInteger employeeId, @NotNull Integer branchId,
                             @NotNull LocalDateTime occurredAt) {}
    public record LogResponse(BigInteger id, BigInteger employeeId, Integer branchId,
                              LocalDateTime occurredAt, Source source) {}
    public record ReportResponse(BigInteger id, BigInteger employeeId, Integer branchId,
                                 LocalDate reportDate, boolean present, LocalDateTime firstLog,
                                 LocalDateTime lastLog, int lateMinutes, int accessCount) {}
    public record ReportGenerationResponse(LocalDate reportDate, int reportsCreatedOrUpdated) {}
}
