package com.Examination.Exam.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Examination.Exam.entity.District;
import com.Examination.Exam.repository.DistrictRepository;
import com.Examination.Exam.service.DistrictService;

@Service

public class DistrictServiceImpl implements DistrictService {

	@Autowired
	private DistrictRepository districtRepository;

	@Override
	public List<District> getDistrictsByStateId(Long stateId) {
		return districtRepository.findByStateId(stateId);
	}

}
