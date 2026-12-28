package com.njbl.attendance.basic;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/branches")
public class BranchController {
    private final BranchRegistry registry;
    public BranchController(BranchRegistry registry) {
        this.registry = registry;
    }
    @GetMapping
    public List<BranchRegistry.BranchInfo> list() {
        return registry.list();
    }
}
