package com.project.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CollegeService {

	@Autowired
	private CollegeRepository repo;
	public List<College> listAll()
	{
	return repo.findAll();
	}
	public void save(College college)
	{
	repo.save(college);
	}
	public College get(Integer college_id)
	{
	return repo.findById(college_id).get();
	}
	public void delete(Integer college_id)
	{
	repo.deleteById(college_id);
	}
}
