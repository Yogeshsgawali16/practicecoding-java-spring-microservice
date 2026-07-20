package com.example;

public class Flight extends AbstactModel {

	private String flightnumber;
	private String operationAirlines;
	private String departureCity;
	private String arrivalCity;

	private String dateandtimedepature;

	public String getFlightnumber() {
		return flightnumber;
	}

	public void setFlightnumber(String flightnumber) {
		this.flightnumber = flightnumber;
	}

	public String getOperationAirlines() {
		return operationAirlines;
	}

	public void setOperationAirlines(String operationAirlines) {
		this.operationAirlines = operationAirlines;
	}

	public String getDepartureCity() {
		return departureCity;
	}

	public void setDepartureCity(String departureCity) {
		this.departureCity = departureCity;
	}

	public String getArrivalCity() {
		return arrivalCity;
	}

	public void setArrivalCity(String arrivalCity) {
		this.arrivalCity = arrivalCity;
	}

	public String getDateandtimedepature() {
		return dateandtimedepature;
	}

	public void setDateandtimedepature(String dateandtimedepature) {
		this.dateandtimedepature = dateandtimedepature;
	}

	@Override
	public String toString() {
		return "Flight [flightnumber=" + flightnumber + ", operationAirlines=" + operationAirlines + ", departureCity="
				+ departureCity + ", arrivalCity=" + arrivalCity + ", dateandtimedepature=" + dateandtimedepature + "]";
	}

}