package clinica.projecto.rest.domain;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "PACIENTE")
public class Paciente {

    @Id
    @Column(name = "ID_PACIENTE")
    private Long idPaciente;

    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    @Column(name = "APELLIDO", nullable = false)
    private String apellido;

    @Column(name = "TELEFONO")
    private String telefono;

    @Column(name = "CORREO")
    private String correo;

    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA_NAC")
    private Date fechaNac;

    public Paciente() {}

    public Paciente(Long idPaciente, String nombre, String apellido) {
        this.idPaciente = idPaciente;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    // Getters y Setters
    public Long getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(Long idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Date getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(Date fechaNac) {
        this.fechaNac = fechaNac;
    }
}
