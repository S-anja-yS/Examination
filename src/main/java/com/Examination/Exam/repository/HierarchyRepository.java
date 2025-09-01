package com.Examination.Exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Examination.Exam.entity.Hierarchy;

@Repository
public interface HierarchyRepository extends JpaRepository<Hierarchy, Integer> {

	Hierarchy findByUsernameAndPassword(String username, String password);

}
