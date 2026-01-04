package edu.seds562.hotelreservationsystem;

import edu.seds562.hotelreservationsystem.adt.List;
import edu.seds562.hotelreservationsystem.domain.Reservation;
import edu.seds562.hotelreservationsystem.io.FileIO;
import edu.seds562.hotelreservationsystem.service.ReservationService;


public class HotelReservationSystem {
	public static void main(String[] args) {
		List<Reservation> reservations = FileIO.getReservationsFromFile();
		ReservationService service = new ReservationService();
		
		service.printPiles("Initial piles (all rooms available)");
		service.processReservationsFirstPass(reservations);
		
		service.printPiles("Piles after reading & processing reservation.txt (first pass)");
		service.printWaitingLines("Waiting lines after first pass");
		
		service.makeBookedOddRoomsAvailable();
		service.printPiles("Piles after making booked odd-numbered rooms available (before processing waiting lines)");
		
		service.processWaitingLineSecondPass();
		service.printWaitingLines("Waiting lines after processing waiting lines (second pass)");
		
		service.printFinalRoomLists();
	}
}
