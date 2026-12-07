package com.example.MiniJob.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.MiniJob.model.PortalUser;

public interface PortalUserRepository
        extends MongoRepository<PortalUser, Long> {
                Optional<PortalUser> findByEmail(String email);

                boolean existsByEmail(String email);
}