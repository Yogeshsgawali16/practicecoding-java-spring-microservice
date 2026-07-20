package com.GarbageCollections;

public class GCdemo {

	public GCdemo() {
		System.out.println(this + " Created ");
	}

	public static void main(String[] args) {
		new GCdemo();
		new GCdemo();
	}

	protected void finalize() {

		System.out.println(this + " Finalized ");

	}

}
