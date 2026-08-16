package com.bharath.jobflow.service;

import com.bharath.jobflow.dto.CreateJobRequest;
import com.bharath.jobflow.entity.Job;
import com.bharath.jobflow.entity.JobStatus;
import com.bharath.jobflow.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job createJob(CreateJobRequest request) {

        Job job = new Job();

        job.setJobName(request.getJobName());
        job.setPayload(request.getPayload());

        job.setStatus(JobStatus.PENDING);

        LocalDateTime now = LocalDateTime.now();

        job.setCreatedAt(now);
        job.setUpdatedAt(now);

        return jobRepository.save(job);
    }
    public Job getJobById(Long id) {

        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }
    public List<Job> getAllJob(){
        return jobRepository.findAll();
    }
    @Transactional
    public Optional<Job> claimNextJob() {

        Optional<Job> optionalJob =
                jobRepository.findFirstByStatusOrderByCreatedAtAsc(
                        JobStatus.PENDING
                );

        if (optionalJob.isEmpty()) {
            return Optional.empty();
        }

        Job job = optionalJob.get();

        job.setStatus(JobStatus.RUNNING);
        job.setUpdatedAt(LocalDateTime.now());

        return Optional.of(job);
    }
}