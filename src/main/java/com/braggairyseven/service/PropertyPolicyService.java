package com.braggairyseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairyseven.domain.PropertyPolicy;
import com.braggairyseven.dto.PropertyPolicyDTO;
import com.braggairyseven.dto.PropertyPolicySearchDTO;
import com.braggairyseven.dto.PropertyPolicyPageDTO;
import com.braggairyseven.dto.PropertyPolicyConvertCriteriaDTO;
import com.braggairyseven.service.GenericService;
import com.braggairyseven.dto.common.RequestDTO;
import com.braggairyseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyPolicyService extends GenericService<PropertyPolicy, Integer> {

	List<PropertyPolicy> findAll();

	ResultDTO addPropertyPolicy(PropertyPolicyDTO propertyPolicyDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyPolicy(PropertyPolicyDTO propertyPolicyDTO, RequestDTO requestDTO);

    Page<PropertyPolicy> getAllPropertyPolicys(Pageable pageable);

    Page<PropertyPolicy> getAllPropertyPolicys(Specification<PropertyPolicy> spec, Pageable pageable);

	ResponseEntity<PropertyPolicyPageDTO> getPropertyPolicys(PropertyPolicySearchDTO propertyPolicySearchDTO);
	
	List<PropertyPolicyDTO> convertPropertyPolicysToPropertyPolicyDTOs(List<PropertyPolicy> propertyPolicys, PropertyPolicyConvertCriteriaDTO convertCriteria);

	PropertyPolicyDTO getPropertyPolicyDTOById(Integer propertyPolicyId);







}





