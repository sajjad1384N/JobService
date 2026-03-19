package com.sajjad.jobms.Job.mapper;

import com.sajjad.jobms.Job.DTO.JobDTO;
import com.sajjad.jobms.Job.Job;
import com.sajjad.jobms.Job.external.Company;
import com.sajjad.jobms.Job.external.Review;

import java.util.List;

public class JobMapper {
    public static JobDTO mapToJobWithCompanyDto(Job job, Company company , List<Review> review){
        JobDTO jobDTO =new JobDTO();
        jobDTO.setId(job.getId());
        jobDTO.setDescription(job.getDescription());
        jobDTO.setLocation(job.getLocation());
        jobDTO.setMinsalary(job.getMinsalary());
        jobDTO.setMaxSalary(job.getMaxSalary());
        jobDTO.setTitle(job.getTitle());
        jobDTO.setCompany(company);
        jobDTO.setReview(review);
        return jobDTO;
    }
}
