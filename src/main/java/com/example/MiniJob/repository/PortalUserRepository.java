package com.example.MiniJob.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.MiniJob.model.PortalUser;

public interface PortalUserRepository
        extends MongoRepository<PortalUser, Long> {
}