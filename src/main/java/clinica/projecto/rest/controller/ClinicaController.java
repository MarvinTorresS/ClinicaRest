/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clinica.projecto.rest.controller;

import clinica.projecto.rest.domain.Clinica;
import clinica.projecto.rest.service.ClinicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clinicas")
@CrossOrigin(origins = "*")
public class ClinicaController {

    @Autowired
    private ClinicaService service;

    @GetMapping
    public List<Clinica> listar() {
        return service.listarClinicas();
    }

    @PostMapping
    public Clinica registrar(@RequestBody Clinica c) {
        return service.registrarClinica(c);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminarClinica(id);
    }
}
