package com.braggairyseven.dao;

import java.util.List;

import com.braggairyseven.dao.GenericDAO;
import com.braggairyseven.domain.Guest;





public interface GuestDAO extends GenericDAO<Guest, Integer> {
  
	List<Guest> findAll();
	






}


