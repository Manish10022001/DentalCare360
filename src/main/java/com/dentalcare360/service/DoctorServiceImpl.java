package com.dentalcare360.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dentalcare360.entity.Doctor;
import com.dentalcare360.repository.DoctorRepository;
@Service
public class DoctorServiceImpl implements DoctorService{
	//defined fiedl to add reference to doctorr repository
	private DoctorRepository doctorRepository;
	
	//injecting doctor repository
	@Autowired
	public DoctorServiceImpl(DoctorRepository theDoctorRepository) {
		doctorRepository = theDoctorRepository;
	}
	
	//method for getting list of all doctors
	@Override
	public List<Doctor> findAll() {
		// TODO Auto-generated method stub
		return doctorRepository.findAll();
	}
	
	//method to get doctor by id
	@Override
	public Doctor findById(int theId) {
		//used java 8 stream feature because, normal method will return type mismatch
		Optional<Doctor> result = doctorRepository.findById(theId);
		
		//created reference variable to hold doctor if found
		Doctor theDoctor = null;
		
		//to check if Optional contain value
		if(result.isPresent()) {
			theDoctor = result.get();
		} else {
			throw new RuntimeException("Did not find doctor id - "+theId);
		}
		
		return theDoctor;
	}
	
	//method for saving , updating the doctor
	@Override
	public Doctor save(Doctor theDoctor) {
		return doctorRepository.save(theDoctor);
	}
	
	//method to delete doctor by id
	@Override
	public void deleteById(int theId) {
		doctorRepository.deleteById(theId);
	}
}
