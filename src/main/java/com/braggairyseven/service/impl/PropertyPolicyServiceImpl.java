package com.braggairyseven.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggairyseven.dao.GenericDAO;
import com.braggairyseven.service.GenericService;
import com.braggairyseven.service.impl.GenericServiceImpl;
import com.braggairyseven.dao.PropertyPolicyDAO;
import com.braggairyseven.domain.PropertyPolicy;
import com.braggairyseven.dto.PropertyPolicyDTO;
import com.braggairyseven.dto.PropertyPolicySearchDTO;
import com.braggairyseven.dto.PropertyPolicyPageDTO;
import com.braggairyseven.dto.PropertyPolicyConvertCriteriaDTO;
import com.braggairyseven.dto.common.RequestDTO;
import com.braggairyseven.dto.common.ResultDTO;
import com.braggairyseven.service.PropertyPolicyService;
import com.braggairyseven.util.ControllerUtils;





@Service
public class PropertyPolicyServiceImpl extends GenericServiceImpl<PropertyPolicy, Integer> implements PropertyPolicyService {

    private final static Logger logger = LoggerFactory.getLogger(PropertyPolicyServiceImpl.class);

	@Autowired
	PropertyPolicyDAO propertyPolicyDao;

	


	@Override
	public GenericDAO<PropertyPolicy, Integer> getDAO() {
		return (GenericDAO<PropertyPolicy, Integer>) propertyPolicyDao;
	}
	
	public List<PropertyPolicy> findAll () {
		List<PropertyPolicy> propertyPolicys = propertyPolicyDao.findAll();
		
		return propertyPolicys;	
		
	}

	public ResultDTO addPropertyPolicy(PropertyPolicyDTO propertyPolicyDTO, RequestDTO requestDTO) {

		PropertyPolicy propertyPolicy = new PropertyPolicy();

		propertyPolicy.setPropertyPolicyId(propertyPolicyDTO.getPropertyPolicyId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		propertyPolicy = propertyPolicyDao.save(propertyPolicy);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PropertyPolicy> getAllPropertyPolicys(Pageable pageable) {
		return propertyPolicyDao.findAll(pageable);
	}

	public Page<PropertyPolicy> getAllPropertyPolicys(Specification<PropertyPolicy> spec, Pageable pageable) {
		return propertyPolicyDao.findAll(spec, pageable);
	}

	public ResponseEntity<PropertyPolicyPageDTO> getPropertyPolicys(PropertyPolicySearchDTO propertyPolicySearchDTO) {
	
			Integer propertyPolicyId = propertyPolicySearchDTO.getPropertyPolicyId(); 
 			String sortBy = propertyPolicySearchDTO.getSortBy();
			String sortOrder = propertyPolicySearchDTO.getSortOrder();
			String searchQuery = propertyPolicySearchDTO.getSearchQuery();
			Integer page = propertyPolicySearchDTO.getPage();
			Integer size = propertyPolicySearchDTO.getSize();

	        Specification<PropertyPolicy> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, propertyPolicyId, "propertyPolicyId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<PropertyPolicy> propertyPolicys = this.getAllPropertyPolicys(spec, pageable);
		
		//System.out.println(String.valueOf(propertyPolicys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(propertyPolicys.getTotalPages()));
		
		List<PropertyPolicy> propertyPolicysList = propertyPolicys.getContent();
		
		PropertyPolicyConvertCriteriaDTO convertCriteria = new PropertyPolicyConvertCriteriaDTO();
		List<PropertyPolicyDTO> propertyPolicyDTOs = this.convertPropertyPolicysToPropertyPolicyDTOs(propertyPolicysList,convertCriteria);
		
		PropertyPolicyPageDTO propertyPolicyPageDTO = new PropertyPolicyPageDTO();
		propertyPolicyPageDTO.setPropertyPolicys(propertyPolicyDTOs);
		propertyPolicyPageDTO.setTotalElements(propertyPolicys.getTotalElements());
		return ResponseEntity.ok(propertyPolicyPageDTO);
	}

	public List<PropertyPolicyDTO> convertPropertyPolicysToPropertyPolicyDTOs(List<PropertyPolicy> propertyPolicys, PropertyPolicyConvertCriteriaDTO convertCriteria) {
		
		List<PropertyPolicyDTO> propertyPolicyDTOs = new ArrayList<PropertyPolicyDTO>();
		
		for (PropertyPolicy propertyPolicy : propertyPolicys) {
			propertyPolicyDTOs.add(convertPropertyPolicyToPropertyPolicyDTO(propertyPolicy,convertCriteria));
		}
		
		return propertyPolicyDTOs;

	}
	
	public PropertyPolicyDTO convertPropertyPolicyToPropertyPolicyDTO(PropertyPolicy propertyPolicy, PropertyPolicyConvertCriteriaDTO convertCriteria) {
		
		PropertyPolicyDTO propertyPolicyDTO = new PropertyPolicyDTO();
		
		propertyPolicyDTO.setPropertyPolicyId(propertyPolicy.getPropertyPolicyId());

	

		
		return propertyPolicyDTO;
	}

	public ResultDTO updatePropertyPolicy(PropertyPolicyDTO propertyPolicyDTO, RequestDTO requestDTO) {
		
		PropertyPolicy propertyPolicy = propertyPolicyDao.getById(propertyPolicyDTO.getPropertyPolicyId());

		propertyPolicy.setPropertyPolicyId(ControllerUtils.setValue(propertyPolicy.getPropertyPolicyId(), propertyPolicyDTO.getPropertyPolicyId()));



        propertyPolicy = propertyPolicyDao.save(propertyPolicy);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PropertyPolicyDTO getPropertyPolicyDTOById(Integer propertyPolicyId) {
	
		PropertyPolicy propertyPolicy = propertyPolicyDao.getById(propertyPolicyId);
			
		
		PropertyPolicyConvertCriteriaDTO convertCriteria = new PropertyPolicyConvertCriteriaDTO();
		return(this.convertPropertyPolicyToPropertyPolicyDTO(propertyPolicy,convertCriteria));
	}







}
