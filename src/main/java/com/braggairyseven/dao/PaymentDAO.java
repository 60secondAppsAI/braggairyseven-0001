package com.braggairyseven.dao;

import java.util.List;

import com.braggairyseven.dao.GenericDAO;
import com.braggairyseven.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


