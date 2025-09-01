package com.braggairyseven.dao;

import java.util.List;

import com.braggairyseven.dao.GenericDAO;
import com.braggairyseven.domain.Document;





public interface DocumentDAO extends GenericDAO<Document, Integer> {
  
	List<Document> findAll();
	






}


