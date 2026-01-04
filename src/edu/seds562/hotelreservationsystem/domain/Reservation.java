package edu.seds562.hotelreservationsystem.domain;

public class Reservation {
	private int reservationId;
	private String customerName;
	private RoomType roomType;
	
	public Reservation() {
		
	}
	
	public Reservation(int reservationId, String customerName, RoomType roomType) {
		this.reservationId = reservationId;
		this.customerName = customerName;
		this.roomType = roomType;
	}

	public int getReservationId() {
		return reservationId;
	}

	public void setReservationId(int reservationId) {
		this.reservationId = reservationId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public RoomType getRoomType() {
		return roomType;
	}

	public void setRoomType(RoomType roomType) {
		this.roomType = roomType;
	}
	
	@Override
	public String toString() {
		return "Reservation ID: " + reservationId + ", Customer Name: " + customerName + ", Room Type: " + roomType.toString();
	}
	
	
}
