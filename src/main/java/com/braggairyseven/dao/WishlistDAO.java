package com.braggairyseven.dao;

import java.util.List;

import com.braggairyseven.dao.GenericDAO;
import com.braggairyseven.domain.Wishlist;





public interface WishlistDAO extends GenericDAO<Wishlist, Integer> {
  
	List<Wishlist> findAll();
	






}


