package com.qsp.service_impl;

import org.springframework.stereotype.Service;

import com.qsp.entites.Student;
import com.qsp.repositories.Student_Repository;
import com.qsp.services.Student_Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class Student_Service_Impl implements Student_Service {

	private final Student_Repository stu_repo;
	
	@Transactional
	@Override
	public String addStudentService(Student stu) {
		Student temp = stu_repo.save(stu);
		return "Student saved with id=" + temp.getId();
	}

}
