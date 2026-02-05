package com.TATTOO_SHOP.service;

import java.util.List;

import com.TATTOO_SHOP.entity.Tattoo;

public interface TattooService {
	 Tattoo addTattoo(Tattoo tattoo);

	    List<Tattoo> getAllTattoos();

	    void deleteTattoo(Long id);
	    
	    Tattoo getTattooById(Long id);
}
