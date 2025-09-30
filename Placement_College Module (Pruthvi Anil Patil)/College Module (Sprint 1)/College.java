package com.project.user;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity
public class College{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer college_id;
	private String college_name;
	private String location;
	private String college_admin;
	
	public Integer getCollege_id() {
		return college_id;
	}
	public void setCollege_id(Integer college_id) {
		this.college_id = college_id;
	}
	public String getCollege_name() {
		return college_name;
	}
	public void setCollege_name(String college_name) {
		this.college_name = college_name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	
	
	public String getCollege_admin() {
		return college_admin;
	}
	public void setCollege_admin(String college_admin) {
		this.college_admin = college_admin;
	}
	public College() {
		super();
		// TODO Auto-generated constructor stub
	}
	public College(Integer college_id, String college_name, String location, String college_admin) {
		super();
		this.college_id = college_id;
		this.college_name = college_name;
		this.location = location;
		this.college_admin = college_admin;
	}
	@Override
	public String toString() {
		return "College [college_id=" + college_id + ", college_name=" + college_name + ", location=" + location
				+ ", college_admin=" + college_admin + "]";
	}
}