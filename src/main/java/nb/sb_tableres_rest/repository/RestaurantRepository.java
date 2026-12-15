package nb.sb_tableres_rest.repository;

import nb.sb_tableres_rest.model.Restaurant;
import org.springframework.data.repository.CrudRepository;

public interface RestaurantRepository extends CrudRepository<Restaurant, Integer> {

}
