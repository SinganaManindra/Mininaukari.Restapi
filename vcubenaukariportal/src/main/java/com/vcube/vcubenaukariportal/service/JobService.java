package com.vcube.vcubenaukariportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.vcube.vcubenaukariportal.exception.DuplicateApplicationException;
import com.vcube.vcubenaukariportal.model.Application;
import com.vcube.vcubenaukariportal.model.Job;
import com.vcube.vcubenaukariportal.model.User;
import com.vcube.vcubenaukariportal.repo.ApplicationRepository;
import com.vcube.vcubenaukariportal.repo.JobRepository;
import com.vcube.vcubenaukariportal.repo.UserRepository;

@Service
public class JobService {

	@Autowired
	JobRepository jobRepo;

	@Autowired
	UserRepository userRepo;

	@Autowired
	ApplicationRepository applicationRepo;
	
	public Page<Job> getJobs(String location, int page, int size) {
        return jobRepo.findByLocationContaining(location, PageRequest.of(page, size));
    }


	public Job postJob(Job job) {
		return jobRepo.save(job);
	}
	
	public User createUser(User user) {
		return userRepo.save(user);
	}

	public Application applyJob(Long userId, Long jobId) throws DuplicateApplicationException  {

		if (applicationRepo.existsByUserIdAndJobId(userId, jobId)) {
			throw new DuplicateApplicationException("Already applied for this job");
		}

		User user = userRepo.findById(userId).orElseThrow();
		Job job = jobRepo.findById(jobId).orElseThrow();

		Application app = new Application();
		app.setUser(user);
		app.setJob(job);

		return applicationRepo.save(app);

	}

}
