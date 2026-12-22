package com.njbl.attendance.attendanceLogs;

import com.njbl.attendance.attendanceLogs.entity.ManualAttendance;
import com.njbl.attendance.attendanceLogs.entity.logData;
import com.njbl.attendance.attendanceLogs.repository.LogDataRepository;
import com.njbl.attendance.attendanceLogs.repository.ManualAttendanceRepository;
import com.njbl.attendance.basic.enums.RequestStatus;
import com.njbl.attendance.basic.enums.Source;
import com.njbl.attendance.basic.enums.Role;
import com.njbl.attendance.user.repository.userRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import static com.njbl.attendance.attendanceLogs.WorkflowDtos.*;

@Service
public class ManualAttendanceService {
    private final ManualAttendanceRepository requests;
    private final userRepository users;
    private final LogDataRepository logs;
    public ManualAttendanceService(ManualAttendanceRepository requests, userRepository users, LogDataRepository logs) {
        this.requests = requests; this.users = users; this.logs = logs;
    }

    @Transactional
    public ManualResponse submit(ManualRequest request) {
        var employee = activeEmployee(request.employeeId());
        ManualAttendance entity = new ManualAttendance(); entity.setUserId(employee.getId());
        entity.setRequestedAt(Timestamp.valueOf(request.requestedAt())); entity.setReason(request.reason());
        entity.setStatus(RequestStatus.PENDING); entity.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        return response(requests.save(entity));
    }
    @Transactional(readOnly = true)
    public List<ManualResponse> own(BigInteger employeeId) { activeEmployee(employeeId); return requests.findByUserIdOrderByCreatedAtDesc(employeeId).stream().map(this::response).toList(); }
    @Transactional(readOnly = true)
    public List<ManualResponse> pending() { return requests.findByStatusOrderByCreatedAtAsc(RequestStatus.PENDING).stream().map(this::response).toList(); }

    @Transactional
    public ManualResponse review(BigInteger id, ReviewRequest review, boolean approve) {
        var manager = users.findById(review.reviewerId()).orElseThrow(() -> new IllegalArgumentException("Reviewer not found"));
        if (manager.getRole() != Role.MANAGER) throw new IllegalArgumentException("Reviewer must have MANAGER role");
        ManualAttendance entity = requests.findById(id).orElseThrow(() -> new IllegalArgumentException("Manual attendance request not found"));
        if (entity.getStatus() == RequestStatus.APPROVED && approve) return response(entity);
        if (entity.getStatus() != RequestStatus.PENDING) throw new IllegalStateException("Request has already been reviewed");
        entity.setStatus(approve ? RequestStatus.APPROVED : RequestStatus.REJECTED); entity.setReviewerId(manager.getId());
        entity.setReviewedAt(Timestamp.valueOf(LocalDateTime.now())); entity.setManagerText(review.note());
        if (approve) {
            var employee = activeEmployee(entity.getUserId());
            logData log = new logData(); log.setUserId(employee.getId()); log.setBranchId(employee.getBranchId());
            log.setOccurredAt(entity.getRequestedAt()); log.setSource(Source.Manual); logs.save(log);
        }
        return response(requests.save(entity));
    }
    private com.njbl.attendance.user.entiry.BaseUser activeEmployee(BigInteger id) {
        var employee = users.findById(id).orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        if (!Boolean.TRUE.equals(employee.getActive())) throw new IllegalArgumentException("Employee is inactive");
        return employee;
    }
    private ManualResponse response(ManualAttendance entity) {
        return new ManualResponse(entity.getId(), entity.getUserId(), entity.getRequestedAt().toLocalDateTime(), entity.getReason(), entity.getStatus(),
                entity.getReviewerId(), entity.getReviewedAt() == null ? null : entity.getReviewedAt().toLocalDateTime(), entity.getManagerText(),
                entity.getCreatedAt() == null ? null : entity.getCreatedAt().toLocalDateTime());
    }
}
