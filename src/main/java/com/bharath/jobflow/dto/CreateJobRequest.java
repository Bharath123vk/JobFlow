package com.bharath.jobflow.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateJobRequest {

    @NotBlank(message = "Job name is required")
    private String jobName;

    @NotBlank(message = "Payload is required")
    private String payload;

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }
}