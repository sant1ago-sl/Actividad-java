package hospitalaria.services;

import hospitalaria.entities.Medico;

import java.util.List;
import java.util.Optional;

public interface MedicoService {
    List<Medico> findAll();
    Optional<Medico> findById(String id);
    void save(Medico medico);
    void delete(String id);

    // Métodos con lógica ManyToMany
    void guardarConEspecialidades(Medico medico, List<String> especialidadIds);
    void actualizarConEspecialidades(Medico medico, List<String> especialidadIds);

    // Método para obtener médicos con especialidades completas
    List<Medico> findAllWithEspecialidades();
}
