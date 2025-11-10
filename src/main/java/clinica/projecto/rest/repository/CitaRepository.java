package clinica.projecto.rest.repository;

import clinica.projecto.rest.domain.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    // Filtros básicos
    List<Cita> findByPaciente_IdPaciente(Long idPaciente);
    List<Cita> findByClinica_IdClinica(Long idClinica);

    // Verificación de conflictos por clínica, fecha y rango [ini, fin)
    @Query("""
           SELECT COUNT(c) FROM Cita c
           WHERE c.clinica.idClinica = :idClinica
             AND c.fechaCita = :fecha
             AND NOT (c.horaFin <= :ini OR c.horaInicio >= :fin)
           """)
    Long countConflictos(Long idClinica, Date fecha, String ini, String fin);
}
