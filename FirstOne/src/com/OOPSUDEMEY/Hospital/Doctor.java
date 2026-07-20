package com.OOPSUDEMEY.Hospital;

public class Doctor {

	int doctorId;
	String name;
	String specializations;

	public Doctor(int doctorId, String name, String specializations) {
		this.doctorId = doctorId;
		this.name = name;
		this.specializations = specializations;
	}

	void Doctorsdetails() {

		System.out.println(" Doctor Id : " + doctorId + " Name : " + name + " specializations : " + specializations);

	}

}
