package com.Examination.Exam.service;

import com.Examination.Exam.vo.HierarchyVO;
import com.Examination.Exam.vo.OneTimeRegVO;

public interface ExamService {
    HierarchyVO login(String username, String password);

	OneTimeRegVO loginApplicant(String username, String password);
}
