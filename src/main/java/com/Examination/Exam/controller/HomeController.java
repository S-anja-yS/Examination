package com.Examination.Exam.controller;

import java.time.LocalDate;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.Examination.Exam.entity.District;
import com.Examination.Exam.entity.OneTimeReg;
import com.Examination.Exam.entity.State;
import com.Examination.Exam.service.DistrictService;
import com.Examination.Exam.service.ExamService;
import com.Examination.Exam.service.OneTimeRegService;
import com.Examination.Exam.service.StateService;
import com.Examination.Exam.vo.HierarchyVO;
import com.Examination.Exam.vo.OneTimeRegVO;

@Controller
public class HomeController {
	
	@Autowired
    private ExamService examService;
	
	@Autowired
    private StateService stateService;
	
	@Autowired
	private DistrictService districtService;
	
	@Autowired
	private OneTimeRegService oneTimeRegService;

    @RequestMapping("/")
    public String showHomePage() {
        return "Home"; 
    }
    
  
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        @RequestParam String userType,
                        HttpSession session,
                        Model model) {

        Object user = null; // can hold either HierarchyVO or OneTimeRegVO

        if ("authority".equalsIgnoreCase(userType)) {
            user = examService.login(username, password);
        } else if ("applicant".equalsIgnoreCase(userType)) {
            user = examService.loginApplicant(username, password);
        }

        if (user != null) {
            session.setAttribute("loggedInUser", user);

            if ("authority".equalsIgnoreCase(userType)) {
                return "redirect:/dashboard";
            } else if ("applicant".equalsIgnoreCase(userType)) {
                return "redirect:/applicant-dashboard";
            }
        }

        model.addAttribute("error", "Invalid credentials");
        return "Home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        HierarchyVO loggedInUser = (HierarchyVO) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", loggedInUser);
        return "dashboard";
    }
    
    @GetMapping("/applicant-dashboard")
    public String applicantDashboard(HttpSession session, Model model) {
    	OneTimeRegVO loggedInUser = (OneTimeRegVO) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", loggedInUser);
        return "applicant-dashboard";
    }
   
    @GetMapping("/api/states")
    @ResponseBody
    public List<State> getStates() {
        return stateService.getAllStates();
    }
    
    @GetMapping("/api/districts/{stateId}")
    @ResponseBody
    public List<District> getDistrictsByState(@PathVariable("stateId") Long stateId) {
        return districtService.getDistrictsByStateId(stateId); 
    }
    
    @PostMapping(value = "/api/registration", consumes = "multipart/form-data")
    public ResponseEntity<OneTimeRegVO> register(
            @RequestParam("name") String name,
            @RequestParam("address") String address,
            @RequestParam("dob") String dob,
            @RequestParam("stateId") Integer stateId,
            @RequestParam("districtId") Integer districtId,
            @RequestParam("pincode") String pincode,
            @RequestParam("imageFile") MultipartFile imageFile,
            @RequestParam("signatureFile") MultipartFile signatureFile,
            @RequestParam("email") String email,
            @RequestParam("mobileNo") String mobileNo
    ) {
        OneTimeRegVO vo = new OneTimeRegVO();
        vo.setName(name);
        vo.setAddress(address);
        vo.setDob(LocalDate.parse(dob));
        vo.setStateId(stateId);
        vo.setDistrictId(districtId);
        vo.setPincode(pincode);
        vo.setImageFile(imageFile);
        vo.setSignatureFile(signatureFile);
        vo.setEmail(email);
        vo.setMobileNo(mobileNo);

        OneTimeReg saved = oneTimeRegService.register(vo);

        // Build response VO (excluding password)
        OneTimeRegVO response = new OneTimeRegVO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setAddress(saved.getAddress());
        response.setDob(saved.getDob());
        response.setStateId(saved.getStateId());
        response.setDistrictId(saved.getDistrictId());
        response.setPincode(saved.getPincode());
        response.setPasswordResetStatus(saved.getPasswordResetStatus());

        return ResponseEntity.ok(response);
    }


}