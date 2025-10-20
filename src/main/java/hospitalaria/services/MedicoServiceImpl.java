package hospitalaria.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import hospitalaria.entities.Medico;
import hospitalaria.entities.Especialidad;
import hospitalaria.dto.MedicoConEspecialidades;
import hospitalaria.repositories.MedicoRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MedicoServiceImpl implements MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private EspecialidadService especialidadService;

    @Override
    public List<Medico> findAll() {
        return medicoRepository.findAll();
    }

    @Override
    public Optional<Medico> findById(String id) {
        return medicoRepository.findById(id);
    }

    @Override
    public void save(Medico medico) {
        medicoRepository.save(medico);
    }

    @Override
    public void delete(String id) {
        medicoRepository.deleteById(id);
    }

    // 🔹 Guardar médico con especialidades
    @Override
    public void guardarConEspecialidades(Medico medico, List<String> especialidadIds) {
        if (especialidadIds != null && !especialidadIds.isEmpty()) {
            medico.setEspecialidadIds(especialidadIds);
        } else {
            medico.setEspecialidadIds(null);
        }
        medicoRepository.save(medico);
    }

    // 🔹 Actualizar médico con especialidades
    @Override
    public void actualizarConEspecialidades(Medico medico, List<String> especialidadIds) {
        Optional<Medico> existente = medicoRepository.findById(medico.getId());
        if (existente.isEmpty()) {
            throw new RuntimeException("No se puede actualizar: médico no existe");
        }

        Medico medicoBD = existente.get();
        medicoBD.setNombre(medico.getNombre());
        medicoBD.setApellido(medico.getApellido());
        medicoBD.setColegiatura(medico.getColegiatura());
        medicoBD.setTelefono(medico.getTelefono());
        medicoBD.setEstado(medico.getEstado());

        if (especialidadIds != null && !especialidadIds.isEmpty()) {
            medicoBD.setEspecialidadIds(especialidadIds);
        } else {
            medicoBD.setEspecialidadIds(null);
        }

        medicoRepository.save(medicoBD);
    }

    @Override
    public List<Medico> findAllWithEspecialidades() {
        // Simplemente devolvemos todos los médicos, las especialidades se manejarán en el controlador
        return medicoRepository.findAll();
    }
}
