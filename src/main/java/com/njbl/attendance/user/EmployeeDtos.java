package com.njbl.attendance.user;

import com.njbl.attendance.basic.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigInteger;

public final class EmployeeDtos {
    private EmployeeDtos() {
    }

    public record EmployeeRequest(@NotBlank String employeeCode, @NotBlank String username,
                                  @NotBlank String name, @NotNull Integer branchId,
                                  String department, String position, @NotNull Role role,
                                  String deviceUserId) {
    }

    public record EmployeeResponse(BigInteger id, String employeeCode, String username, String name,
                                   Integer branchId, String department, String position, Role role,
                                   String deviceUserId, Boolean active) {
    }
}
