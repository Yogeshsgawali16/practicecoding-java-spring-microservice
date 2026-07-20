package com.DAO;

import java.util.HashMap;

import com.example.Flight;
import com.example.Reservation;

public class ReservationDAOImpl implements ReservationsDAO {
	HashMap<Long, Flight> flights;
	HashMap<Long, Reservation> reservations;
	long reservationId;

	public ReservationDAOImpl() {

		reservations = new HashMap<Long, Reservation>();

		flights = new HashMap<Long, Flight>();
		Flight flight = new Flight();
		flight.setId(1l);
		flight.setDepartureCity("Pune");
		flight.setFlightnumber("123434");
		flight.setOperationAirlines("Indian");
		flight.setArrivalCity("Pune");
		flight.setDateandtimedepature("22-02-2022 9PM");

		flights.put(flight.getId(), flight);

		Flight flight2 = new Flight();
		flight2.setId(2l);
		flight2.setDepartureCity("Mumbai");
		flight2.setFlightnumber("9876");
		flight2.setOperationAirlines("PK");
		flight2.setArrivalCity("Delhi");
		flight2.setDateandtimedepature("26-02-2022 1PM");

		flights.put(flight2.getId(), flight2);

	}

	@Override
	public Reservation bookflight(Reservation reservation) {
		// TODO Auto-generated method stub

		Flight flight = flights.get(reservation.getFlightId());
		reservation.setFlight(flight);
		reservationId = reservationId + 1;
		reservation.setId(reservationId);
		reservations.put(reservationId, reservation);
		return reservation;
	}

}
