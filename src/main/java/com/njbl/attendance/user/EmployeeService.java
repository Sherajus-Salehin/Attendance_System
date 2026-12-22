package com.njbl.attendance.user;

import com.njbl.attendance.basic.BranchRegistry;
import com.njbl.attendance.user.entiry.BaseUser;
import com.njbl.attendance.user.repository.userRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.List;

import static com.njbl.attendance.user.EmployeeDtos.*;

@Service
public class EmployeeService {
    private final userRepository users;
    private final BranchRegistry branches;

    public EmployeeService(userRepository users, BranchRegistry branches) {
        this.users = users;
        this.branches = branches;
    }

    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        validateBranch(request.branchId());
        checkUnique(request, null);
        BaseUser user = new BaseUser();
        apply(user, request);
        user.setActive(true);
        return response(users.save(user));
    }

    @Transactional(readOnly = true)
    public EmployeeResponse get(BigInteger id) { return response(find(id)); }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> active() { return users.findByActiveTrueOrderByIdAsc().stream().map(this::response).toList(); }

    @Transactional
    public EmployeeResponse update(BigInteger id, EmployeeRequest request) {
        BaseUser user = find(id);
        validateBranch(request.branchId());
        checkUnique(request, id);
        apply(user, request);
        return response(users.save(user));
    }

    @Transactional
    public void deactivate(BigInteger id) {
        BaseUser user = find(id);
        user.setActive(false);
        users.save(user);
    }

    private BaseUser find(BigInteger id) { return users.findById(id).orElseThrow(() -> new IllegalArgumentException("Employee not found")); }
    private void validateBranch(Integer branchId) { if (!branches.contains(branchId)) throw new IllegalArgumentException("Unknown branchId"); }

    private void checkUnique(EmployeeRequest request, BigInteger id) {
        boolean duplicate = id == null
                ? users.existsByEmployeeCode(request.employeeCode()) || users.existsByUsername(request.username())
                : users.existsByEmployeeCodeAndIdNot(request.employeeCode(), id) || users.existsByUsernameAndIdNot(request.username(), id);
        if (request.deviceUserId() != null && !request.deviceUserId().isBlank()) {
            duplicate |= id == null ? users.existsByDeviceUserId(request.deviceUserId()) : users.existsByDeviceUserIdAndIdNot(request.deviceUserId(), id);
        }
        if (duplicate) throw new IllegalStateException("Employee code, username, and device user ID must be unique");
    }

    private void apply(BaseUser user, EmployeeRequest request) {
        user.setEmployeeCode(request.employeeCode()); user.setUsername(request.username()); user.setName(request.name());
        user.setBranchId(request.branchId()); user.setDepartment(request.department()); user.setPosition(request.position());
        user.setRole(request.role()); user.setDeviceUserId(request.deviceUserId());
    }

    private EmployeeResponse response(BaseUser user) {
        return new EmployeeResponse(user.getId(), user.getEmployeeCode(), user.getUsername(), user.getName(), user.getBranchId(),
                user.getDepartment(), user.getPosition(), user.getRole(), user.getDeviceUserId(), user.getActive());
    }
}
