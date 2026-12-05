package com.example.MiniJob.repository;

import com.example.MiniJob.model.RevokedToken;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RevokedTokenRepository
        extends MongoRepository<RevokedToken, String> {

    boolean existsByTokenHash(String tokenHash);
}