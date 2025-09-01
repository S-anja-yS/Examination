package com.Examination.Exam.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "state")
public class State {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer stateid;

    private String state;

    private String stateCode;

}
