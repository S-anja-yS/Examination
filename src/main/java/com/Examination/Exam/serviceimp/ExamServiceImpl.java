package com.Examination.Exam.serviceimp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Examination.Exam.entity.Hierarchy;
import com.Examination.Exam.entity.OneTimeReg;
import com.Examination.Exam.repository.HierarchyRepository;
import com.Examination.Exam.repository.OneTimeRegRepository;
import com.Examination.Exam.service.ExamService;
import com.Examination.Exam.vo.HierarchyVO;
import com.Examination.Exam.vo.OneTimeRegVO;

@Service
public class ExamServiceImpl implements ExamService {

    @Autowired
    private HierarchyRepository hierarchyRepository;

    @Autowired
    private OneTimeRegRepository oneTimeRegRepository;

    // Mapper for authority users
    private HierarchyVO mapToVO(Hierarchy entity) {
        HierarchyVO vo = new HierarchyVO();
        vo.setId(entity.getId());
        vo.setUserType(entity.getUserType());
        vo.setUsername(entity.getUsername());
        vo.setPassword(entity.getPassword()); // ⚠ consider not exposing
        vo.setAdministrator(entity.getAdministrator());
        vo.setName(entity.getName());
        vo.setEmail(entity.getEmail());
        vo.setMobileNo(entity.getMobile_no());
        return vo;
    }

    @Override
    public HierarchyVO login(String username, String password) {
        Hierarchy user = hierarchyRepository.findByUsernameAndPassword(username, password);
        if (user != null) {
            return mapToVO(user);
        }
        return null;
    }

    @Override
    public OneTimeRegVO loginApplicant(String username, String password) {
        OneTimeReg user = oneTimeRegRepository.findByEmailAndPassword(username, password);
        if (user != null) {
            return mapToVOApplicant(user); // ✅ fixed extra semicolon
        }
        return null;
    }

    private OneTimeRegVO mapToVOApplicant(OneTimeReg entity) {
        OneTimeRegVO vo = new OneTimeRegVO();
        vo.setId(entity.getId());
        vo.setName(entity.getName());
        vo.setAddress(entity.getAddress());
        vo.setDob(entity.getDob());
        vo.setStateId(entity.getStateId());
        vo.setDistrictId(entity.getDistrictId());
        vo.setPincode(entity.getPincode());
        vo.setImagePath(entity.getImagePath());
        vo.setSignaturePath(entity.getSignaturePath());
        vo.setPassword(entity.getPassword()); // ⚠ consider not exposing
        vo.setPasswordResetStatus(entity.getPasswordResetStatus());
        return vo;
    }
}
