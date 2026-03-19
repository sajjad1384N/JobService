package com.sajjad.jobms.Job;

import com.sajjad.jobms.Job.DTO.JobDTO;

import java.util.List;

public interface JobService {
    public List<JobDTO> findAll();
    void createJob(Job job);

    JobDTO getJobByid(Long id);

    boolean deleteJobById(Long id);

    boolean updateJobById(long id, Job updateJob);
}
