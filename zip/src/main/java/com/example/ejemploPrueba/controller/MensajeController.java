package com.example.ejemploPrueba.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ejemploPrueba.model.Mensaje;
import com.example.ejemploPrueba.service.MensajeService;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeController {
    
    @Autowired
    private MensajeService mensajeService;

    @GetMapping
    public ResponseEntity<List<Mensaje>> getAllMensajes() {
        List<Mensaje> mensajes = mensajeService.findAll();
        if (mensajes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mensajes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mensaje> getMensajeById(@PathVariable Integer id) {
        Mensaje mensaje = mensajeService.findById(id);
        if (mensaje == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mensaje);
    }


    @PostMapping
    public ResponseEntity<Mensaje> createMensaje(Mensaje mensaje) {
        Mensaje savedMensaje = mensajeService.save(mensaje);
        return ResponseEntity.ok(savedMensaje);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMensaje(@PathVariable Integer id) {
        mensajeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
