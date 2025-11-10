/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package clinica.projecto.rest.service;

import clinica.projecto.rest.domain.Clinica;
import clinica.projecto.rest.repository.ClinicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClinicaService {

    @Autowired
    private ClinicaRepository repo;

    public List<Clinica> listarClinicas() {
        return repo.findAll();
    }

    public Clinica registrarClinica(Clinica c) {
        // Generar ID automático (máx 10 dígitos)
        if (c.getIdClinica() == null) {
            long id = (long) (Math.random() * 9_000_000_000L) + 1_000_000_000L;
            c.setIdClinica(id);
        }
        return repo.save(c);
    }

    public void eliminarClinica(Long id) {
        repo.deleteById(id);
    }
}

