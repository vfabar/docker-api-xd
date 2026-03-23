package com.example.ejemploPrueba.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import com.example.ejemploPrueba.model.Mensaje;
import com.example.ejemploPrueba.repository.MensajeRepository;
@Service
@Transactional
public class MensajeService {
    
    @Autowired
    private MensajeRepository mensajeRepository;

    public List<Mensaje> findAll() {
        return mensajeRepository.findAll();
    }

    public Mensaje findById(Integer id) {
        return mensajeRepository.findById(id).orElse(null);
    }

    public Mensaje save(Mensaje mensaje) {
        return mensajeRepository.save(mensaje);
    }

    public void deleteById(Integer id) {
        mensajeRepository.deleteById(id);
    }
}
