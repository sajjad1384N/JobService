package com.sajjad.jobms.Job;

import com.sajjad.jobms.Job.DTO.JobDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api")
public class JobController {
   private JobService jobService;
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }
    @GetMapping("/jobs")
    public ResponseEntity<List<JobDTO>> findAllJob(){
        return  new ResponseEntity<>(jobService.findAll(),HttpStatus.OK);
    }
    @PostMapping("/job")
    public ResponseEntity<String> createJob(@RequestBody Job job){
       jobService.createJob(job);
        return new ResponseEntity<>("Job Added",HttpStatus.CREATED);
    }
    @GetMapping("/job/{id}")
    public ResponseEntity<JobDTO> getJobById(@PathVariable Long id){
        JobDTO jobDTO =jobService.getJobByid(id);
         if(jobDTO !=null){
             return new ResponseEntity<>(jobDTO, HttpStatus.OK);
         }
         return new ResponseEntity<>(jobDTO,HttpStatus.NO_CONTENT);
    }
    @DeleteMapping("/job/{id}")
    public ResponseEntity<String>deleteJobById( @PathVariable Long id){
       boolean delete=  jobService.deleteJobById(id);
       if(delete){
           return new ResponseEntity<>("job has been deleted",HttpStatus.OK);
       }
        else{
            return new ResponseEntity<>("no job found",HttpStatus.NOT_FOUND);
       }
    }
    @PutMapping("/job/{id}")
    public ResponseEntity<String>updateJobById( @PathVariable long id,@RequestBody Job updateJob){
        boolean update=jobService.updateJobById(id,updateJob);
        if(update){
            return new ResponseEntity<>("job updated",HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
