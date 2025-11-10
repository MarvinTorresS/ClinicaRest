package clinica.projecto.rest.service;

import clinica.projecto.rest.domain.Cita;
import clinica.projecto.rest.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

    @Autowired
    private CitaRepository repo;

    public List<Cita> listarCitas() {
        return repo.findAll();
    }

    public Cita buscarPorId(Long id) {
        Optional<Cita> op = repo.findById(id);
        return op.orElse(null);
    }

    public List<Cita> listarPorPaciente(Long idPaciente) {
        return repo.findByPaciente_IdPaciente(idPaciente);
    }

    public List<Cita> listarPorClinica(Long idClinica) {
        return repo.findByClinica_IdClinica(idClinica);
    }

    public boolean estaDisponible(Long idClinica, Date fecha, String ini, String fin) {
        // true si NO hay solapamientos
        return repo.countConflictos(idClinica, fecha, ini, fin) == 0L;
    }

    public Cita registrarCita(Cita c) {
        if (c.getIdCita() == null) {
            long id = (long) (Math.random() * 9_000_000_000_000_00L) + 1_000_000_000_000_00L;
            c.setIdCita(id);
        }
        return repo.save(c);
    }

    public Cita actualizarCita(Cita c) {
        return repo.save(c);
    }

    public void eliminarCita(Long id) {
        repo.deleteById(id);
    }
}
