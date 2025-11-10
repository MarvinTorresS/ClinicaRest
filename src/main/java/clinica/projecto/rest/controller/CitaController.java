package clinica.projecto.rest.controller;

import clinica.projecto.rest.domain.Cita;
import clinica.projecto.rest.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
@CrossOrigin // si el cliente JavaFX y el back están en hosts distintos, nos evita problemas
public class CitaController {

    @Autowired
    private CitaService service;

    @GetMapping
    public List<Cita> listar() {
        return service.listarCitas();
    }

    @GetMapping("/{id}")
    public Cita porId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/por-paciente/{idPaciente}")
    public List<Cita> porPaciente(@PathVariable Long idPaciente) {
        return service.listarPorPaciente(idPaciente);
    }

    @GetMapping("/por-clinica/{idClinica}")
    public List<Cita> porClinica(@PathVariable Long idClinica) {
        return service.listarPorClinica(idClinica);
    }

    @GetMapping("/disponible")
    public boolean disponible(
            @RequestParam Long idClinica,
            @RequestParam Date fechaCita,
            @RequestParam String horaInicio,
            @RequestParam String horaFin) {
        return service.estaDisponible(idClinica, fechaCita, horaInicio, horaFin);
    }

    @PostMapping
    public Cita crear(@RequestBody Cita c) {
        return service.registrarCita(c);
    }

    @PutMapping("/{id}")
    public Cita actualizar(@PathVariable Long id, @RequestBody Cita c) {
        c.setIdCita(id);
        return service.actualizarCita(c);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminarCita(id);
    }
}
