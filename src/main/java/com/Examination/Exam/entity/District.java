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
@Table(name = "district")
public class District {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "districtid")
    private Long districtid;

    @Column(name = "district_name", nullable = false)
    private String districtName;

    @Column(name = "district_code")
    private String districtCode;

    @Column(name = "State_id", nullable = false)
    private Long stateId; // Foreign key to State entity
}