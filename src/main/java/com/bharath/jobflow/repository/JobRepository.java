package com.bharath.jobflow.repository;
import com.bharath.jobflow.entity.JobStatus;
import java.util.List;
import com.bharath.jobflow.entity.Job;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;
import java.util.Optional;

public interface JobRepository extends JpaRepository<Job, Long> {
   List<Job> findByStatus(JobStatus status);
   @Lock(LockModeType.PESSIMISTIC_WRITE)
   Optional<Job> findFirstByStatusOrderByCreatedAtAsc(JobStatus status);
}