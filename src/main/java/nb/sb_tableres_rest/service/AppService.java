package nb.sb_tableres_rest.service;

import nb.sb_tableres_rest.dto.*;
import nb.sb_tableres_rest.model.Reservation;
import nb.sb_tableres_rest.model.Restaurant;
import nb.sb_tableres_rest.repository.ReservationRepository;
import nb.sb_tableres_rest.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;

@Service
public class AppService {
    private final RestaurantRepository restaurantRepo;
    private final ReservationRepository reservationRepo;

    @Autowired
    public AppService(RestaurantRepository restaurantRepo, ReservationRepository reservationRepo) {
        this.restaurantRepo = restaurantRepo;
        this.reservationRepo = reservationRepo;
    }

    public RestaurantResponseDTO getAllRestaurants() {
        return new RestaurantResponseDTO(StreamSupport.stream(restaurantRepo.findAll().spliterator(), false).map(this::convertRestaurantToDTO).toList());
    }

    public AvailableTimeResponseDTO getAvailableTimes(AvailableTimeRequestDTO availableTimeRequestDTO) {
        AvailableTimeResponseDTO dto = new AvailableTimeResponseDTO(new ArrayList<>());

        Optional<Restaurant> restaurantOpt = restaurantRepo.findById(availableTimeRequestDTO.getRestaurantId());

        if (restaurantOpt.isPresent()) {
            Restaurant restaurant = restaurantOpt.get();

            if (restaurant.getCapacity() >= availableTimeRequestDTO.getPerson()) {
                Map<Integer, Integer> timesMap = IntStream.range(restaurant.getOpen(), restaurant.getClose()).boxed().collect(Collectors.toMap(t -> t, t -> 0));

                List<Reservation> reservations = reservationRepo.getReservationsByRestaurant(availableTimeRequestDTO);

                reservations.forEach(reservation -> {
                    for (int hour = reservation.getStartTime(); hour < reservation.getEndTime(); hour++) {
                        timesMap.put(hour, timesMap.get(hour) + reservation.getPerson());
                    }
                });

                dto.setTimeList(timesMap.entrySet().stream().filter(entry -> availableTimeRequestDTO.getPerson() <= (restaurant.getCapacity() - entry.getValue())).map(Map.Entry::getKey).toList());
            }
        } else {
            throw new RestClientResponseException("Restaurant not found", HttpStatus.BAD_REQUEST, "", null, null, null);
        }

        return dto;
    }

    public SimpleResponseDTO reserve(ReserveRequestDTO reserveRequestDTO) {
        SimpleResponseDTO dto = new SimpleResponseDTO("NOK");

        if (reserveRequestDTO.getEndTime() <= reserveRequestDTO.getStartTime()) {
            throw new RestClientResponseException("Incorrect reservation timeline", HttpStatus.BAD_REQUEST, "", null, null, null);
        }

        Optional<Restaurant> restaurantOpt = restaurantRepo.findById(reserveRequestDTO.getRestaurantId());

        if (restaurantOpt.isPresent()) {
            Restaurant restaurant = restaurantOpt.get();

            List<Integer> timeList = new ArrayList<>(getAvailableTimes(new AvailableTimeRequestDTO(reserveRequestDTO.getRestaurantId(), reserveRequestDTO.getDay(), reserveRequestDTO.getPerson())).getTimeList());
            timeList.add(restaurant.getClose());

            for (int hour = reserveRequestDTO.getStartTime(); hour <= reserveRequestDTO.getEndTime(); hour++) {
                if (!timeList.contains(hour)) {
                    throw new RestClientResponseException("Incorrect reservation timeline", HttpStatus.BAD_REQUEST, "", null, null, null);
                }
            }
        } else {
            throw new RestClientResponseException("Restaurant not found", HttpStatus.BAD_REQUEST, "", null, null, null);
        }

        Reservation reservation = reservationRepo.save(new Reservation(null, reserveRequestDTO.getRestaurantId(), reserveRequestDTO.getName(), reserveRequestDTO.getEmail(), reserveRequestDTO.getPerson(), reserveRequestDTO.getDay(), reserveRequestDTO.getStartTime(), reserveRequestDTO.getEndTime()));

        if (reservation.getId() != null) {
            dto.setMessage(reservation.getId().toString());
        }

        return dto;
    }

    private RestaurantDTO convertRestaurantToDTO(Restaurant restaurant) {
        return new RestaurantDTO(restaurant.getId(), restaurant.getName(), restaurant.getCapacity(), restaurant.getOpen(), restaurant.getClose());
    }
}
