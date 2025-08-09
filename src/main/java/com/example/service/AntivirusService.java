package com.example.service;

import com.example.models.Antivirus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class AntivirusService {

    public List<Antivirus> listAllAntivirus() {
        return Antivirus.listAll();
    }

    @Transactional
    public Antivirus createAntivirus(Antivirus antivirus) {
        antivirus.persist();
        return antivirus;
    }

    public Antivirus getAntivirusById(Long id) {
        return Antivirus.findById(id);
    }
}
