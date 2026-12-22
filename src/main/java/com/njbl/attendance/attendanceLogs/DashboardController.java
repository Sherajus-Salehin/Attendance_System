package com.njbl.attendance.attendanceLogs;

import org.springframework.web.bind.annotation.*;
import java.math.BigInteger;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final DashboardService service;
    public DashboardController(DashboardService service) { this.service = service; }
    @GetMapping
    public DashboardService.DashboardResponse get(@RequestParam(required = false) LocalDate date,
                                                   @RequestParam(required = false) Integer branchId,
                                                   @RequestParam(required = false) String department,
                                                   @RequestParam(required = false) String position,
                                                   @RequestParam(required = false) BigInteger employeeId) {
        return service.get(date, branchId, department, position, employeeId);
    }
}
