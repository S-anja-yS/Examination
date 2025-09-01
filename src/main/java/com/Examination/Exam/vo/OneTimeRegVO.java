package com.Examination.Exam.vo;

import java.time.LocalDate;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;


@Data

public class OneTimeRegVO {

    private Long id;
    private String name;
    private String address;
    private LocalDate dob;
    private Integer stateId;
    private Integer districtId;
    private String pincode;
    private String imagePath;
    private String signaturePath;
    private String password;
    private Boolean passwordResetStatus;
    private MultipartFile imageFile;     // uploaded file
    private MultipartFile signatureFile; 
    private String email;
    private String mobileNo;
}