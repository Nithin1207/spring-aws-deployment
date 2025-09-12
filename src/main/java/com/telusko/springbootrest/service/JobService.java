package com.telusko.springbootrest.service;

import java.util.List;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.springbootrest.model.JobPost;
import com.telusko.springbootrest.repo.JobRepo;

@Service
public class JobService {

	@Autowired
	private JobRepo repo;

	// Get all jobs
	public List<JobPost> getAllJobs() {
		return repo.findAll();
	}

	// Get job by id
	public JobPost getJob(Integer postId) {
		return repo.findById(postId).orElse(new JobPost());
	}

	// Add a new job
	public void addJob(JobPost jobPost) {
		repo.save(jobPost);
	}

	// Update a job
	public void updateJob(JobPost jobPost) {
		repo.save(jobPost);
	}

	// Delete job by id
	public void deleteJob(Integer postId) {
		repo.deleteById(postId);
	}

	// Load sample data
	public void load() {
		List<JobPost> jobs = Arrays.asList(
				new JobPost(1, "Software Engineer", "Exciting opportunity for a skilled software engineer.", 3,
						Arrays.asList("Java", "Spring", "SQL", "API")),
				new JobPost(2, "Data Scientist", "Join our data science team and work on cutting-edge projects.", 5,
						Arrays.asList("Python", "Machine Learning", "TensorFlow", "API")),
				new JobPost(3, "Frontend Developer", "Create amazing user interfaces with our talented frontend team.",
						2, Arrays.asList("JavaScript", "React", "CSS", "API")),
				new JobPost(4, "Network Engineer", "Design and maintain our robust network infrastructure.", 4,
						Arrays.asList("Cisco", "Routing", "Firewalls")),
				new JobPost(5, "UX Designer by nithin", "Shape the user experience with your creative design skills.",
						3,
						Arrays.asList("UI/UX Design", "Adobe XD", "Prototyping")));

		repo.saveAll(jobs);
	}

	// Search jobs by keyword
	public List<JobPost> search(String keyword) {
		return repo.findByPostProfileContainingOrPostDescContaining(keyword, keyword);
	}
}
