package com.Examination.Exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Examination.Exam.entity.State;

public interface StateRepository extends JpaRepository<State, Integer> {
	
	
}

