package hospitalaria.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import hospitalaria.entities.Medico;

public interface MedicoRepository extends MongoRepository<Medico, String> {

}
