package com.njbl.attendance.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** Forwards clean browser routes to their pre-rendered Next.js static export pages. */
@Controller
public class StaticFrontendController {
    @GetMapping({"/employees", "/employees/"})
    public String employees() { return "forward:/employees/index.html"; }

    @GetMapping({"/attendance", "/attendance/"})
    public String attendance() { return "forward:/attendance/index.html"; }

    @GetMapping({"/leave", "/leave/"})
    public String leave() { return "forward:/leave/index.html"; }

    @GetMapping({"/manual-attendance", "/manual-attendance/"})
    public String manualAttendance() { return "forward:/manual-attendance/index.html"; }

    @GetMapping({"/login", "/login/"})
    public String login() { return "forward:/login/index.html"; }
}
