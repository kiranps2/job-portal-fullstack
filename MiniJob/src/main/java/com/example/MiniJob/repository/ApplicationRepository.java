package com.example.MiniJob.repository;

import com.example.MiniJob.model.Application;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository
        extends MongoRepository<Application, Long> {

    List<Application> findAllByOrderByAppliedDateDesc();

    List<Application> findByUserIdOrderByAppliedDateDesc(Long userId);

    Optional<Application> findByUserIdAndJobId(Long userId, Long jobId);

    boolean existsByUserIdAndJobId(Long userId, Long jobId);
}