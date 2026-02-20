package com.gearup.service;

import com.gearup.dto.RegisterServiceCenterRequest;
import com.gearup.model.*;
import com.gearup.repository.ServiceCenterRepository;
import com.gearup.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceCenterService {

    private final ServiceCenterRepository serviceCenterRepository;
    private final UserRepository userRepository;

    // ---------------- REGISTER CENTER ----------------

    public void registerCenter(RegisterServiceCenterRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ServiceCenter center = ServiceCenter.builder()
                .ownerId(user.getId())
                .name(request.getName())
                .location(request.getLocation())
                .contactNumber(request.getContactNumber())
                .approvalStatus(ApprovalStatus.PENDING)
                .build();

        serviceCenterRepository.save(center);
    }

    // ---------------- ADMIN: VIEW PENDING ----------------

    public List<ServiceCenter> getPendingCenters() {
        return serviceCenterRepository.findByApprovalStatus(ApprovalStatus.PENDING);
    }

    // ---------------- ADMIN: APPROVE ----------------

    public void approveCenter(String id) {

        ServiceCenter center = serviceCenterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Center not found"));

        center.setApprovalStatus(ApprovalStatus.APPROVED);
        serviceCenterRepository.save(center);
    }

    // ---------------- ADMIN: REJECT ----------------

    public void rejectCenter(String id) {

        ServiceCenter center = serviceCenterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Center not found"));

        center.setApprovalStatus(ApprovalStatus.REJECTED);
        serviceCenterRepository.save(center);
    }

    // ---------------- CUSTOMER: VIEW APPROVED ----------------

    public List<ServiceCenter> getApprovedCenters() {
        return serviceCenterRepository.findByApprovalStatus(ApprovalStatus.APPROVED);
    }
}
