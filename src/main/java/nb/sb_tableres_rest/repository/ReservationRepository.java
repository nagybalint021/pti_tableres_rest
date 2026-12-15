package nb.sb_tableres_rest.repository;

import nb.sb_tableres_rest.model.Reservation;
import org.springframework.data.repository.CrudRepository;

public interface ReservationRepository extends CrudRepository<Reservation, Integer> {

}
