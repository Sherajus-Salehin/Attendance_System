package com.njbl.attendance.attendanceLogs;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;

import static com.njbl.attendance.attendanceLogs.AttendanceDtos.*;

@RestController
@RequestMapping("/api/attendance-logs")
public class AttendanceLogController {
    private final AttendanceLogService service;
    public AttendanceLogController(AttendanceLogService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public LogResponse create(@Valid @RequestBody LogRequest request) { return service.create(request); }
    @GetMapping
    public List<LogResponse> find(@RequestParam(required = false) LocalDate date,
                                  @RequestParam(required = false) BigInteger employeeId,
                                  @RequestParam(required = false) Integer branchId) { return service.find(date, employeeId, branchId); }
}
