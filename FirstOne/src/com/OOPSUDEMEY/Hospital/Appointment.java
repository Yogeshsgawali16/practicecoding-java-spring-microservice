package com.OOPSUDEMEY.Hospital;

public class Appointment {

	int AppointmnetId;
	Patients patients;
	Doctor doctor;
	Payments payments;

	public Appointment(int AppointmnetId, Patients patients, Doctor doctor, Payments payments) {

		this.AppointmnetId = AppointmnetId;
		this.patients = patients;
		this.doctor = doctor;
		this.payments = payments;

	}

	void bookAppointments() {

		System.out.println("AppointmnetId : " + AppointmnetId);

		payments.makePayments();
		doctor.Doctorsdetails();
		patients.patients();

		if (payments.status) {
			System.out.println("Appointment booked successfully!");
		} else {
			System.out.println("Appointment booking failed due to payment issue.");
		}
	}

}
