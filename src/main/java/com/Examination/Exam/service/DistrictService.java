package com.Examination.Exam.service;

import java.util.List;

import com.Examination.Exam.entity.District;

public interface DistrictService {

	List<District> getDistrictsByStateId(Long stateId);

}
