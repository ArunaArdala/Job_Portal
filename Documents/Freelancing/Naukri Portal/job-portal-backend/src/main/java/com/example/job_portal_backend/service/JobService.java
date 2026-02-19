package com.example.job_portal_backend.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.job_portal_backend.entity.Company;
import com.example.job_portal_backend.entity.Job;
import com.example.job_portal_backend.repository.CompanyRepository;
import com.example.job_portal_backend.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private CompanyRepository companyRepository;

    public Job postJob(Long companyId,Job job) {
    	
    	Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        job.setCompany(company);
        return jobRepository.save(job);
    }
}

