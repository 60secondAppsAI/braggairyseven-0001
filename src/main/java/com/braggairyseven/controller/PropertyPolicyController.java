package com.braggairyseven.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggairyseven.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairyseven.domain.PropertyPolicy;
import com.braggairyseven.dto.PropertyPolicyDTO;
import com.braggairyseven.dto.PropertyPolicySearchDTO;
import com.braggairyseven.dto.PropertyPolicyPageDTO;
import com.braggairyseven.service.PropertyPolicyService;
import com.braggairyseven.dto.common.RequestDTO;
import com.braggairyseven.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/propertyPolicy")
@RestController
public class PropertyPolicyController {

	private final static Logger logger = LoggerFactory.getLogger(PropertyPolicyController.class);

	@Autowired
	PropertyPolicyService propertyPolicyService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PropertyPolicy> getAll() {

		List<PropertyPolicy> propertyPolicys = propertyPolicyService.findAll();
		
		return propertyPolicys;	
	}

	@GetMapping(value = "/{propertyPolicyId}")
	@ResponseBody
	public PropertyPolicyDTO getPropertyPolicy(@PathVariable Integer propertyPolicyId) {
		
		return (propertyPolicyService.getPropertyPolicyDTOById(propertyPolicyId));
	}

 	@RequestMapping(value = "/addPropertyPolicy", method = RequestMethod.POST)
	public ResponseEntity<?> addPropertyPolicy(@RequestBody PropertyPolicyDTO propertyPolicyDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyPolicyService.addPropertyPolicy(propertyPolicyDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/propertyPolicys")
	public ResponseEntity<PropertyPolicyPageDTO> getPropertyPolicys(PropertyPolicySearchDTO propertyPolicySearchDTO) {
 
		return propertyPolicyService.getPropertyPolicys(propertyPolicySearchDTO);
	}	

	@RequestMapping(value = "/updatePropertyPolicy", method = RequestMethod.POST)
	public ResponseEntity<?> updatePropertyPolicy(@RequestBody PropertyPolicyDTO propertyPolicyDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyPolicyService.updatePropertyPolicy(propertyPolicyDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
