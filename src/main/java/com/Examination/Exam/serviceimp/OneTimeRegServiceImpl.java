package com.Examination.Exam.serviceimp;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Examination.Exam.entity.OneTimeReg;
import com.Examination.Exam.repository.OneTimeRegRepository;
import com.Examination.Exam.service.OneTimeRegService;
import com.Examination.Exam.vo.OneTimeRegVO;
import org.springframework.beans.factory.annotation.Value;

@Service
public class OneTimeRegServiceImpl implements OneTimeRegService {

	 private final OneTimeRegRepository repository;

	    @Value("${file.upload-dir}")
	    private String uploadDir;

	    public OneTimeRegServiceImpl(OneTimeRegRepository repository) {
	        this.repository = repository;
	    }

	    @Override
	    public OneTimeReg register(OneTimeRegVO vo) {
	        OneTimeReg entity = new OneTimeReg();

	        entity.setName(vo.getName());
	        entity.setAddress(vo.getAddress());
	        entity.setDob(vo.getDob());
	        entity.setStateId(vo.getStateId());
	        entity.setDistrictId(vo.getDistrictId());
	        entity.setPincode(vo.getPincode());

	        // Handle file upload
	        String imagePath = saveFile(vo.getImageFile(), "images");
	        String signaturePath = saveFile(vo.getSignatureFile(), "signatures");

	        entity.setImagePath(imagePath);
	        entity.setSignaturePath(signaturePath);
	        entity.setEmail(vo.getEmail());
	        entity.setMobile_no(vo.getMobileNo());

	        return repository.save(entity);
	    }

	    private String saveFile(MultipartFile file, String subFolder) {
	        if (file == null || file.isEmpty()) {
	            return null;
	        }

	        try {
	            // Ensure folder exists
	            Path folderPath = Paths.get(uploadDir, subFolder);
	            Files.createDirectories(folderPath);

	            // Unique filename
	            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
	            Path filePath = folderPath.resolve(filename);

	            // Save file
	            file.transferTo(filePath.toFile());

	            return filePath.toString();
	        } catch (IOException e) {
	            throw new RuntimeException("Failed to save file: " + file.getOriginalFilename(), e);
	        }
	    }
	}

