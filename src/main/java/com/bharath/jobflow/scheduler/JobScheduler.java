package com.bharath.jobflow.scheduler;

import com.bharath.jobflow.worker.JobWorker;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;

@Component
public class JobScheduler {

    private final JobWorker jobWorker;
    private final ExecutorService executorService;

    public JobScheduler(JobWorker jobWorker,
                        ExecutorService executorService) {
        this.jobWorker = jobWorker;
        this.executorService = executorService;
    }

    @Scheduled(fixedDelay = 5000)
    public void runJobWorker() {

        executorService.submit(
                jobWorker::processJobs
        );
    }
}