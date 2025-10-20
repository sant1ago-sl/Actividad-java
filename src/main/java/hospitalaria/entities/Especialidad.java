package hospitalaria.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "especialidades")
public class Especialidad {
    @Id
    private String id;

    @Field("nombre")
    private String nombre;

    @Field("descripcion")
private String descripcion;
    
    @Field("medicoIds")
    private List<String> medicoIds = new ArrayList<>();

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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<String> getMedicoIds() {
        return medicoIds;
    }

    public void setMedicoIds(List<String> medicoIds) {
        this.medicoIds = medicoIds;
    }

    @Override
    public String toString() {
        return "{" +
                "id: " + id +
                ", nombre: '" + nombre + '\'' +
                ", descripcion: '" + descripcion + '\'' +
                ", medicoIds: " + medicoIds +
                '}';
    }
}
