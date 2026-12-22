package com.njbl.attendance.attendanceLogs;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigInteger;
import java.util.List;
import static com.njbl.attendance.attendanceLogs.WorkflowDtos.*;

@RestController
@RequestMapping("/api/manual-attendance-requests")
public class ManualAttendanceController {
    private final ManualAttendanceService service;
    public ManualAttendanceController(ManualAttendanceService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public ManualResponse submit(@Valid @RequestBody ManualRequest request) { return service.submit(request); }
    @GetMapping public List<ManualResponse> own(@RequestParam BigInteger employeeId) { return service.own(employeeId); }
    @GetMapping("/pending") public List<ManualResponse> pending() { return service.pending(); }
    @PostMapping("/{id}/approve") public ManualResponse approve(@PathVariable BigInteger id, @Valid @RequestBody ReviewRequest request) { return service.review(id, request, true); }
    @PostMapping("/{id}/reject") public ManualResponse reject(@PathVariable BigInteger id, @Valid @RequestBody ReviewRequest request) { return service.review(id, request, false); }
}
