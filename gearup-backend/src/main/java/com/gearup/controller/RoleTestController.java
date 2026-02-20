package com.gearup.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleTestController {

    @GetMapping("/api/admin/dashboard")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String adminOnly() {
        return "Admin access granted";
    }

    @GetMapping("/api/customer/home")
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    public String customerOnly() {
        return "Customer access granted";
    }

    @GetMapping("/api/service-center/panel")
    @PreAuthorize("hasAuthority('ROLE_SERVICE_CENTER')")
    public String serviceCenterOnly() {
        return "Service Center access granted";
    }
}
