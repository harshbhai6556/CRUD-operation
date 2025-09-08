package com.example.CRUD.operation.project.service;

import com.example.CRUD.operation.project.model.Job;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {
    private List<Job> jobs = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public List<Job> findAll() {
        return jobs;
    }

    @Override
    public Job findById(Long id) {
        return jobs.stream().filter(job -> job.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Job save(Job job) {
        job.setId(nextId++);
        jobs.add(job);
        return job;
    }

    @Override
    public Job update(Long id, Job job) {
        Job existing = findById(id);
        if (existing != null) {
            existing.setTitle(job.getTitle());
            existing.setDescription(job.getDescription());
        }
        return existing;
    }

    @Override
    public void delete(Long id) {
        jobs.removeIf(job -> job.getId().equals(id));
    }
}
