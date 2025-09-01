package com.Examination.Exam.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(schema="examination",catalog="examination",name="authority_hierarchy_setup")
public class Hierarchy {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@Column(name = "user_type")
	private String userType;	

	@Column(name = "username")
	private String username;
	
	@Column(name = "password")
	private String password;
	
	
	@Column(name = "administrator")
	private String administrator;
	
	
	@Column(name = "name")
	private String name;
	
	
	@Column(name = "email")
	private String email;
	
	
	@Column(name = "mobile_no")
	private String mobile_no;
}
