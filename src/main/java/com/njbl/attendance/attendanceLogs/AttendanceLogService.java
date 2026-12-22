package com.njbl.attendance.attendanceLogs;

import com.njbl.attendance.attendanceLogs.entity.logData;
import com.njbl.attendance.attendanceLogs.repository.LogDataRepository;
import com.njbl.attendance.basic.BranchRegistry;
import com.njbl.attendance.basic.enums.Source;
import com.njbl.attendance.user.repository.userRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

import static com.njbl.attendance.attendanceLogs.AttendanceDtos.*;

@Service
public class AttendanceLogService {
    private final LogDataRepository logs;
    private final userRepository users;
    private final BranchRegistry branches;
    private final ZoneId zone;

    public AttendanceLogService(LogDataRepository logs, userRepository users, BranchRegistry branches,
                                org.springframework.core.env.Environment environment) {
        this.logs = logs; this.users = users; this.branches = branches;
        this.zone = ZoneId.of(environment.getProperty("attendance.time-zone", "Asia/Dhaka"));
    }

    @Transactional
    public LogResponse create(LogRequest request) {
        var user = users.findById(request.employeeId()).orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        if (!Boolean.TRUE.equals(user.getActive())) throw new IllegalArgumentException("Employee is inactive");
        if (!branches.contains(request.branchId())) throw new IllegalArgumentException("Unknown branchId");
        if (!request.branchId().equals(user.getBranchId())) throw new IllegalArgumentException("branchId does not match employee branch");
        logData log = new logData(); log.setUserId(request.employeeId()); log.setBranchId(request.branchId());
        log.setOccurredAt(Timestamp.valueOf(request.occurredAt())); log.setSource(Source.Manual);
        return response(logs.save(log));
    }

    @Transactional(readOnly = true)
    public List<LogResponse> find(LocalDate date, BigInteger employeeId, Integer branchId) {
        LocalDate target = date == null ? LocalDate.now(zone) : date;
        Timestamp start = Timestamp.valueOf(target.atStartOfDay());
        Timestamp end = Timestamp.valueOf(target.plusDays(1).atStartOfDay());
        if (branchId != null && !branches.contains(branchId)) throw new IllegalArgumentException("Unknown branchId");
        List<logData> found;
        if (employeeId != null) found = logs.findByUserIdAndOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(employeeId, start, end);
        else if (branchId != null) found = logs.findByBranchIdAndOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(branchId, start, end);
        else found = logs.findByOccurredAtGreaterThanEqualAndOccurredAtLessThanOrderByOccurredAtAsc(start, end);
        if (branchId != null && employeeId != null) found = found.stream().filter(log -> branchId.equals(log.getBranchId())).toList();
        return found.stream().map(this::response).toList();
    }

    private LogResponse response(logData log) {
        return new LogResponse(log.getId(), log.getUserId(), log.getBranchId(), log.getOccurredAt().toLocalDateTime(), log.getSource());
    }
}
