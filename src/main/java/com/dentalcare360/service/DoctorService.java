package com.dentalcare360.service;

import java.util.List;

import com.dentalcare360.entity.Doctor;

public interface DoctorService {
	List<Doctor> findAll(); 
	
	//rest of methods
	Doctor findById(int theId);
	Doctor save(Doctor theDoctor);
	void deleteById(int theId);
}
