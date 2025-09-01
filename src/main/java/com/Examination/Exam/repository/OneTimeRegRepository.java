package com.Examination.Exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Examination.Exam.entity.OneTimeReg;

@Repository
public interface OneTimeRegRepository extends JpaRepository<OneTimeReg, Long> {


	OneTimeReg findByName(String username);

	OneTimeReg findByEmailAndPassword(String username, String password);
}

