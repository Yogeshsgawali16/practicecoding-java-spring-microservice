package com.test;

import com.DAO.ReservationDAOImpl;
import com.DAO.ReservationsDAO;
import com.example.Passenger;
import com.example.Reservation;

public class test {

	public static void main(String[] args) {

		ReservationsDAO dao = new ReservationDAOImpl();

		Reservation reservation = new Reservation();
		Passenger passenger = new Passenger();
		reservation.setPass(passenger);
		passenger.setId(223l);
		passenger.setFirstname("Yogesh");
		passenger.setMiddlename("Satwaji");
		passenger.setLname("Gawali");
		reservation.setFlightId(123L);
		reservation.setPass(passenger);

		System.out.println(dao.bookflight(reservation).toString());

	}
}
