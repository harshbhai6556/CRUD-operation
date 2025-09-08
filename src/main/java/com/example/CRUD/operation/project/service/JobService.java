package com.example.CRUD.operation.project.service;

import com.example.CRUD.operation.project.model.Job;
import java.util.List;

public interface JobService {
    List<Job> findAll();
    Job findById(Long id);
    Job save(Job job);
    Job update(Long id, Job job);
    void delete(Long id);
}
