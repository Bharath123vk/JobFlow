package com.bharath.jobflow.controller;

import com.bharath.jobflow.dto.CreateJobRequest;
import com.bharath.jobflow.entity.Job;
import com.bharath.jobflow.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Job createJob(@Valid @RequestBody CreateJobRequest request) {

        return jobService.createJob(request);
    }

    @GetMapping
    public List<Job> getALLJob() {

        return jobService.getAllJob();
    }

    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {

        return jobService.getJobById(id);
    }

}