package com.project.user;

import java.util.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;


@RestController
public class CollegeController {

	@Autowired
	private CollegeService service;
	
	@GetMapping("/college")
	public List<College> list()
	{
	return service.listAll();
	}
	@GetMapping("/college/{college_id}")
	public ResponseEntity<College> get(@PathVariable Integer college_id)
	{
	try
	{
	College college = service.get(college_id);
	return new ResponseEntity<College>(college, HttpStatus.OK);
	}
	catch (NoSuchElementException e)
	{
	return new ResponseEntity<College>(HttpStatus.NOT_FOUND);
	}
	}
	// RESTful API method for Create operation
	@PostMapping("/college")
	public void add(@RequestBody College college)
	{
	service.save(college);
	}
	// RESTful API method for Update operation
	@PutMapping("/college/{college_id}")
	public ResponseEntity<?> update(@RequestBody College college, @PathVariable Integer college_id)
	{
	try
	{
	College existCollege = service.get(college_id);
	service.save(college);
	return new ResponseEntity<>(HttpStatus.OK);
	}
	catch (NoSuchElementException e)
	{
	return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	}
	// RESTful API method for Delete operation
	@DeleteMapping("/college/{college_id}")
	public void delete(@PathVariable Integer college_id)
	{
	service.delete(college_id);
	}
}
