package com.TATTOO_SHOP.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TATTOO_SHOP.entity.Tattoo;
import com.TATTOO_SHOP.repository.TattooRepository;

@Service
public class TattooServiceImpl implements TattooService {

    @Autowired
    private TattooRepository tattooRepository;

    @Override
    public Tattoo addTattoo(Tattoo tattoo) {
        return tattooRepository.save(tattoo);
    }

    @Override
    public List<Tattoo> getAllTattoos() {
        return tattooRepository.findAll();
    }

    @Override
    public void deleteTattoo(Long id) {
        tattooRepository.deleteById(id);
    }
    @Override
    public Tattoo getTattooById(Long id) {
        return tattooRepository.findById(id).orElse(null); // 🔥 FIX
    }
}
