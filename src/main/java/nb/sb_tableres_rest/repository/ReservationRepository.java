package nb.sb_tableres_rest.repository;

import nb.sb_tableres_rest.dto.AvailableTimeRequestDTO;
import nb.sb_tableres_rest.model.Reservation;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReservationRepository extends CrudRepository<Reservation, Integer> {
    @Query("SELECT time FROM reservation WHERE day = :#{#dto.day} GROUP BY time HAVING ((SELECT capacity FROM restaurant WHERE id = :#{#dto.restaurantId}) - SUM(person)) < :#{#dto.person}")
    List<Integer> getNotAvailableTimes(@Param("dto") AvailableTimeRequestDTO dto);
}
