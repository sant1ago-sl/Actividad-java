package hospitalaria.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import hospitalaria.entities.Especialidad;

public interface EspecialidadRepository extends MongoRepository<Especialidad, String> {
}
