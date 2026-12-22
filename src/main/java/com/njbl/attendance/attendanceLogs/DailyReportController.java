package com.njbl.attendance.attendanceLogs;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

import static com.njbl.attendance.attendanceLogs.AttendanceDtos.*;

@RestController
@RequestMapping("/api/reports/daily")
public class DailyReportController {
    private final DailyReportService service;
    public DailyReportController(DailyReportService service) { this.service = service; }
    @PostMapping("/generate") @ResponseStatus(HttpStatus.OK)
    public ReportGenerationResponse generate(@RequestParam(required = false) LocalDate date) { return service.generate(date); }
    @GetMapping public List<ReportResponse> find(@RequestParam(required = false) LocalDate date) { return service.forDate(date); }
}
