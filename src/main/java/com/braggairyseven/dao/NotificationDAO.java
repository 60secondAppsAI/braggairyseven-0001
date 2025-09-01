package com.braggairyseven.dao;

import java.util.List;

import com.braggairyseven.dao.GenericDAO;
import com.braggairyseven.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


