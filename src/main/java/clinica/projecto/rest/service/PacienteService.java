/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package clinica.projecto.rest.service;

import clinica.projecto.rest.domain.Paciente;
import clinica.projecto.rest.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository repo;

    public List<Paciente> listarPacientes() {
        return repo.findAll();
    }
    public Paciente registrarPaciente(Paciente p) {
    // Si no viene ID, generar uno dentro del rango permitido por Oracle (máx 10 dígitos)
    if (p.getIdPaciente() == null) {
        long id = (long) (Math.random() * 9_000_000_000L) + 1_000_000_000L; // genera entre 1000000000 y 9999999999
        p.setIdPaciente(id);
    }

    return repo.save(p);
}


    public void eliminarPaciente(Long id) {
        repo.deleteById(id);
    }
}

