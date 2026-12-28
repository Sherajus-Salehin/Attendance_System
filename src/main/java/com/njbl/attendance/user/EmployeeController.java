package com.njbl.attendance.user;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

import static com.njbl.attendance.user.EmployeeDtos.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse create(@Valid @RequestBody EmployeeRequest request) {
        return service.create(request);
    }

    @GetMapping("/{id}")
    public EmployeeResponse get(@PathVariable BigInteger id) {
        return service.get(id);
    }

    @GetMapping
    public List<EmployeeResponse> active() {
        return service.active();
    }

    @PutMapping("/{id}")
    public EmployeeResponse update(@PathVariable BigInteger id, @Valid @RequestBody EmployeeRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable BigInteger id) {
        service.deactivate(id);
    }
}
