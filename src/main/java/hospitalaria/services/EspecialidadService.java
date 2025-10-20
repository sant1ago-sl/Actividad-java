package hospitalaria.services;

import hospitalaria.entities.Especialidad;

import java.util.List;
import java.util.Optional;

public interface EspecialidadService {
    List<Especialidad> findAll();
    Optional<Especialidad> findById(String id);
    List<Especialidad> findAllById(List<String> ids);
    void save(Especialidad especialidad);
    void delete(String id);
}
