package com.njbl.attendance.attendanceLogs;

import com.njbl.attendance.basic.enums.LeaveType;
import com.njbl.attendance.basic.enums.RequestStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class WorkflowDtos {
    private WorkflowDtos() {}
    public record ManualRequest(@NotNull BigInteger employeeId, @NotNull LocalDateTime requestedAt, @NotBlank String reason) {}
    public record LeaveRequestBody(@NotNull BigInteger employeeId, @NotNull LeaveType type, @NotNull LocalDate startDate,
                                   @NotNull LocalDate endDate, @NotBlank String reason) {}
    public record ReviewRequest(@NotNull BigInteger reviewerId, String note) {}
    public record ManualResponse(BigInteger id, BigInteger employeeId, LocalDateTime requestedAt, String reason,
                                 RequestStatus status, BigInteger reviewerId, LocalDateTime reviewedAt, String reviewNote,
                                 LocalDateTime createdAt) {}
    public record LeaveResponse(BigInteger id, BigInteger employeeId, LeaveType type, LocalDate startDate, LocalDate endDate,
                                String reason, RequestStatus status, BigInteger reviewerId, LocalDateTime reviewedAt,
                                LocalDateTime createdAt) {}
}
