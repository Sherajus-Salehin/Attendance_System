package com.njbl.attendance.attendanceLogs;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigInteger;
import java.util.List;
import static com.njbl.attendance.attendanceLogs.WorkflowDtos.*;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {
    private final LeaveRequestService service;
    public LeaveRequestController(LeaveRequestService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public LeaveResponse submit(@Valid @RequestBody LeaveRequestBody request) { return service.submit(request); }
    @GetMapping public List<LeaveResponse> own(@RequestParam BigInteger employeeId) { return service.own(employeeId); }
    @GetMapping("/pending") public List<LeaveResponse> pending() { return service.pending(); }
    @PostMapping("/{id}/approve") public LeaveResponse approve(@PathVariable BigInteger id, @Valid @RequestBody ReviewRequest request) { return service.review(id, request, true); }
    @PostMapping("/{id}/reject") public LeaveResponse reject(@PathVariable BigInteger id, @Valid @RequestBody ReviewRequest request) { return service.review(id, request, false); }
}
