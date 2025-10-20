package hospitalaria.dto;

import hospitalaria.entities.Especialidad;

import java.util.List;

public class MedicoConEspecialidades {
    private String id;
    private String nombre;
    private String apellido;
    private String colegiatura;
    private String telefono;
    private String estado;
    private List<Especialidad> especialidades;

    public MedicoConEspecialidades() {}

    public MedicoConEspecialidades(String id, String nombre, String apellido, String colegiatura,
                                   String telefono, String estado, List<Especialidad> especialidades) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.colegiatura = colegiatura;
        this.telefono = telefono;
        this.estado = estado;
        this.especialidades = especialidades;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getColegiatura() {
        return colegiatura;
    }

    public void setColegiatura(String colegiatura) {
        this.colegiatura = colegiatura;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<Especialidad> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(List<Especialidad> especialidades) {
        this.especialidades = especialidades;
    }
}
