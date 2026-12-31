package com.qsp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qsp.entites.Student;

@Repository
public interface Student_Repository  extends JpaRepository<Student, Integer>{

}
