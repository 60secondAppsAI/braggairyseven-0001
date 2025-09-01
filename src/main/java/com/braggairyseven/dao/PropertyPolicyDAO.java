package com.braggairyseven.dao;

import java.util.List;

import com.braggairyseven.dao.GenericDAO;
import com.braggairyseven.domain.PropertyPolicy;





public interface PropertyPolicyDAO extends GenericDAO<PropertyPolicy, Integer> {
  
	List<PropertyPolicy> findAll();
	






}


