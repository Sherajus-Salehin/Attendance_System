package com.njbl.attendance.attendanceLogs;

import com.njbl.attendance.attendanceLogs.entity.LeaveRequest;
import com.njbl.attendance.attendanceLogs.repository.LeaveRequestRepository;
import com.njbl.attendance.basic.enums.RequestStatus;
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
public class LeaveRequestService {
    private final LeaveRequestRepository requests;
    private final userRepository users;
    public LeaveRequestService(LeaveRequestRepository requests, userRepository users) { this.requests = requests; this.users = users; }

    @Transactional
    public LeaveResponse submit(LeaveRequestBody request) {
        activeEmployee(request.employeeId());
        if (request.endDate().isBefore(request.startDate())) throw new IllegalArgumentException("endDate must be on or after startDate");
        LeaveRequest entity = new LeaveRequest(); entity.setUserId(request.employeeId()); entity.setType(request.type());
        entity.setStartDate(Timestamp.valueOf(request.startDate().atStartOfDay())); entity.setEndDate(Timestamp.valueOf(request.endDate().atStartOfDay()));
        entity.setReason(request.reason()); entity.setSratus(RequestStatus.PENDING); entity.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        return response(requests.save(entity));
    }
    @Transactional(readOnly = true)
    public List<LeaveResponse> own(BigInteger employeeId) { activeEmployee(employeeId); return requests.findByUserIdOrderByCreatedAtDesc(employeeId).stream().map(this::response).toList(); }
    @Transactional(readOnly = true)
    public List<LeaveResponse> pending() { return requests.findBySratusOrderByCreatedAtAsc(RequestStatus.PENDING).stream().map(this::response).toList(); }
    @Transactional
    public LeaveResponse review(BigInteger id, ReviewRequest review, boolean approve) {
        var manager = users.findById(review.reviewerId()).orElseThrow(() -> new IllegalArgumentException("Reviewer not found"));
        if (manager.getRole() != Role.MANAGER) throw new IllegalArgumentException("Reviewer must have MANAGER role");
        LeaveRequest entity = requests.findById(id).orElseThrow(() -> new IllegalArgumentException("Leave request not found"));
        if (entity.getSratus() != RequestStatus.PENDING) throw new IllegalStateException("Request has already been reviewed");
        entity.setSratus(approve ? RequestStatus.APPROVED : RequestStatus.REJECTED); entity.setReviwer(manager.getId());
        entity.setReviewedAt(Timestamp.valueOf(LocalDateTime.now()));
        return response(requests.save(entity));
    }
    private void activeEmployee(BigInteger id) {
        var employee = users.findById(id).orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        if (!Boolean.TRUE.equals(employee.getActive())) throw new IllegalArgumentException("Employee is inactive");
    }
    private LeaveResponse response(LeaveRequest entity) {
        return new LeaveResponse(entity.getId(), entity.getUserId(), entity.getType(),
                new Timestamp(entity.getStartDate().getTime()).toLocalDateTime().toLocalDate(),
                new Timestamp(entity.getEndDate().getTime()).toLocalDateTime().toLocalDate(), entity.getReason(), entity.getSratus(),
                entity.getReviwer(), entity.getReviewedAt() == null ? null : entity.getReviewedAt().toLocalDateTime(),
                entity.getCreatedAt() == null ? null : entity.getCreatedAt().toLocalDateTime());
    }
}
