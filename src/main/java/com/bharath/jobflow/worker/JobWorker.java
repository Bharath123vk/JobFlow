package com.bharath.jobflow.worker;

import com.bharath.jobflow.entity.Job;
import com.bharath.jobflow.entity.JobStatus;
import com.bharath.jobflow.service.JobService;
import com.bharath.jobflow.repository.JobRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class JobWorker {

    private final JobService jobService;
    private final JobRepository jobRepository;

    public JobWorker(JobService jobService,
                     JobRepository jobRepository) {
        this.jobService = jobService;
        this.jobRepository = jobRepository;
    }

    public void processJobs() {

        Optional<Job> optionalJob = jobService.claimNextJob();

        if (optionalJob.isEmpty()) {
            return;
        }

        Job job = optionalJob.get();

        System.out.println(
                "Processing Job: " + job.getId()
        );

        try {

            // Simulate actual job processing
            Thread.sleep(3000);

            job.setStatus(JobStatus.COMPLETED);
            job.setUpdatedAt(LocalDateTime.now());

            jobRepository.save(job);

            System.out.println(
                    "Completed Job: " + job.getId()
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            job.setStatus(JobStatus.FAILED);
            job.setUpdatedAt(LocalDateTime.now());

            jobRepository.save(job);
        }
    }
}