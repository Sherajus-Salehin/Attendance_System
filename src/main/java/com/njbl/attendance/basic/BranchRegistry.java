package com.njbl.attendance.basic;

import com.njbl.attendance.basic.enums.Branch;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class BranchRegistry {
    public boolean contains(Integer branchId) {
        return branchId != null && branchId >= 0 && branchId < Branch.values().length;
    }

    public List<BranchInfo> list() {
        return Arrays.stream(Branch.values())
                .map(branch -> new BranchInfo(branch.ordinal(), branch.name()))
                .toList();
    }

    public record BranchInfo(Integer id, String name) {}
}
