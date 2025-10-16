package com.dentalcare360.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dentalcare360.entity.Doctor;
import com.dentalcare360.service.DoctorService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

@RestController
@RequestMapping("/")
public class DoctorRestController {
	//defining field to add reference to DoctorService
	private DoctorService doctorService;
	private ObjectMapper objectMapper; //injected field for patchmapping
	//injecting constructor           inject field for objectmapper
	@Autowired
	public DoctorRestController(DoctorService theDoctorService,ObjectMapper theObjectMapper ) {
		doctorService = theDoctorService;
		objectMapper = theObjectMapper;
	}
	
	//expose "/doctors" to get list of all doctors
	@GetMapping("/doctors")
	public List<Doctor> findAll(){
		return doctorService.findAll();
	}
	
	//read single value "/doctors/{doctorId}"
	@GetMapping("/doctors/{doctorId}")
	public Doctor getDoctorById(@PathVariable int doctorId) {
		//to get id
		Doctor theDoctor = doctorService.findById(doctorId);
		
		if(theDoctor == null) {
			throw new RuntimeException("Doctore id not found -"+doctorId);
		}
		return theDoctor;
	}
	
	//add mapping for POST "/doctors" to add new doctor
	@PostMapping("/doctors") //request body used to bind data to json
	public Doctor save(@RequestBody Doctor theDoctor) {
		theDoctor.setId(0); //setId(0) to ensure that new id is created not updated
		Doctor dbDoctor = doctorService.save(theDoctor);
		return dbDoctor;
	}
	
	//add mapping for PUT '/doctors' to update existing doctors, this updates all values not specific values
	@PutMapping("/doctors")
	public Doctor updateDoctor(@RequestBody Doctor theDoctor) {
		Doctor dbDoctor = doctorService.save(theDoctor);
		return dbDoctor;
	}
	
	//add mapping for DELETE '/doctors/{doctorId}' - to delete doctor
	@DeleteMapping("/doctors/{doctorId}")
	public String deleteDoctor(@PathVariable int doctorId) {
		//find doctor by id
		Doctor tempDoctor = doctorService.findById(doctorId);
		if(tempDoctor == null) {
			throw new RuntimeException("Doctor id not found -"+doctorId);
		}
		
		doctorService.deleteById(doctorId);
		return "Deleted Doctor Id - "+doctorId;
	}
	
	// mapping to update specific fields use patch mapping
	@PatchMapping("/doctors/{doctorId}")
	public Doctor patchEmployee(@PathVariable int doctorId,
								  @RequestBody Map<String,Object> patchPayLoad) {
		Doctor tempDoctor = doctorService.findById(doctorId);
		
		//throwin exception if null
		if(tempDoctor == null) {
			throw new RuntimeException("Doctor id not found -"+doctorId);
		}
		
		//throw exception if request body contains id
		if(patchPayLoad.containsKey("id")) {
			throw new RuntimeException("Doctor id is not allowed in request body - "+doctorId);
		}
		
		Doctor patchDoctor = apply(patchPayLoad, tempDoctor);
		return null;
	}
	
	//apply method from patchmapping
	private Doctor apply(Map<String,Object> patchPayLoad, Doctor tempDoctor) {
		//convert doctor object to a JSON object node
		ObjectNode doctorNode = objectMapper.convertValue(tempDoctor, ObjectNode.class);
		
		//convert the patchPayLoad map to a JSON object node
		ObjectNode patchNode = objectMapper.convertValue(patchPayLoad,ObjectNode.class);
		//Merge the patch updates into the doctor node
		doctorNode.setAll(patchNode);
		return objectMapper.convertValue(doctorNode,Doctor.class);
	}
}
