package com.gearup.repository;

import com.gearup.model.ApprovalStatus;
import com.gearup.model.ServiceCenter;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ServiceCenterRepository
        extends MongoRepository<ServiceCenter, String> {

    List<ServiceCenter> findByApprovalStatus(ApprovalStatus status);

    List<ServiceCenter> findByOwnerId(String ownerId);
}
