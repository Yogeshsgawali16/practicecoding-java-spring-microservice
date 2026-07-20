package com.OOPSUDEMEY.Hospital;

public class HospitalMain {
	public static void main(String[] args) {

		Patients patients = new Patients(1, "Yogesh", 30);
		Doctor doctor = new Doctor(101, "Dr Viyansh Gawali", "Cardiologist");
		Payments payments = new Payments("Debit Card", 1000.34);
		Appointment appointment = new Appointment(109132, patients, doctor, payments);
		appointment.bookAppointments();

	}

}
