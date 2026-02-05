package com.mb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mb.entity.Student;
import java.util.Optional;


@Repository
public interface StudentRepo extends JpaRepository<Student, Long>{
	
	Optional<Student> findByEmail(String email);

}
