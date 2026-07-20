package com.example;

public class Reservation extends AbstactModel {

	private Passenger pass;
	private Flight flight;
	private long flightId;

	public Passenger getPass() {
		return pass;
	}

	public void setPass(Passenger pass) {
		this.pass = pass;
	}

	public Flight getFlight() {
		return flight;
	}

	public void setFlight(Flight flight) {
		this.flight = flight;
	}

	public long getFlightId() {
		return flightId;
	}

	public void setFlightId(long flightId) {
		this.flightId = flightId;
	}

	@Override
	public String toString() {
		return "Reservation [pass=" + pass + ", flight=" + flight + ", flightId=" + flightId + "]";
	}

}
