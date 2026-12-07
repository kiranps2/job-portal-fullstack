package com.example.MiniJob.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.MiniJob.model.Job;

public interface JobRepository extends MongoRepository<Job, Long> {

}