package com.sajjad.jobms.Job.Impl;
import com.sajjad.jobms.Job.DTO.JobDTO;
import com.sajjad.jobms.Job.Job;
import com.sajjad.jobms.Job.JobRepository;
import com.sajjad.jobms.Job.JobService;
import com.sajjad.jobms.Job.client.CompanyClient;
import com.sajjad.jobms.Job.external.Company;
import com.sajjad.jobms.Job.external.Review;
import com.sajjad.jobms.Job.mapper.JobMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobSerivceImp implements JobService {
   // private List<Job>jobs=new ArrayList<>();
    JobRepository jobRepository;
   // private long nextid=1l;
    @Autowired
    RestTemplate restTemplate;
    private CompanyClient companyClient;

    public JobSerivceImp(JobRepository jobRepository,CompanyClient companyClient) {
        this.jobRepository = jobRepository;
        this.companyClient=companyClient;
    }

    @Override
    public List<JobDTO> findAll() {

        List<Job> jobs= jobRepository.findAll();
        return jobs.stream().map(this::convertToDto).collect(Collectors.toList());
    }
 private JobDTO convertToDto(Job job){


     Company company=companyClient.getCompany(job.getCompanyId());
           ResponseEntity<List<Review>>reviewRespons= restTemplate.exchange("http://localhost:9090/companies/1/reviews/1 " + job.getCompanyId(), HttpMethod.GET, null, new ParameterizedTypeReference<List<Review>>() {
                       });
           List<Review>reviews=reviewRespons.getBody();
     JobDTO jobDTO = JobMapper.mapToJobWithCompanyDto(job,company,reviews);
     jobDTO.setCompany(company);
     return jobDTO;
 }
    @Override
    public void createJob(Job job) {
       // job.setId(nextid++);
     jobRepository.save(job);
    }

    @Override
    public JobDTO getJobByid(Long id) {

      Job job= jobRepository.findById(id).orElse(null);
      return convertToDto(job);
    }

    @Override
    public boolean deleteJobById(Long id) {
       try{
jobRepository.deleteById(id);
return true;
       }catch (Exception e){
           return false;
       }
    }

    @Override
    public boolean updateJobById(long id, Job updateJob) {
        Optional<Job> optional=jobRepository.findById(id);
            if(optional.isPresent()){
                Job job=optional.get();
                job.setDescription(updateJob.getDescription());
                job.setLocation(updateJob.getLocation());
                job.setMinsalary(updateJob.getMinsalary());
                job.setMaxSalary(updateJob.getMaxSalary());
                job.setTitle(updateJob.getTitle());
                jobRepository.save(job);
                return true;
        }
        return false;
    }
}
