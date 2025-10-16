package com.dentalcare360.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dentalcare360.entity.Doctor;
//step2													<Entitytye, primarykey>
public interface DoctorRepository extends JpaRepository<Doctor,Integer>{
	//no neddt to write anything as i used Jpa repository, it gives us the methods automatically
}
