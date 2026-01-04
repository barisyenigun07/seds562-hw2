package edu.seds562.hotelreservationsystem.io;

import java.io.*;

import edu.seds562.hotelreservationsystem.adt.List;
import edu.seds562.hotelreservationsystem.domain.Reservation;
import edu.seds562.hotelreservationsystem.domain.RoomType;

public class FileIO {
	public static List<Reservation> getReservationsFromFile() {
		List<Reservation> reservations = new List<>();
		
		try {
			BufferedReader br = new BufferedReader(new FileReader("src/reservations.txt"));
			String line;
			
			while ((line = br.readLine()) != null) {
				if (line.startsWith("Reservation")) continue;
				String[] data = line.split(",");
				Integer reservationId = Integer.parseInt(data[0]);
				String customerName = data[1];
				RoomType roomType = RoomType.fromText(data[2]);
				Reservation reservation = new Reservation(reservationId, customerName, roomType);
				reservations.add(reservation);
			}
			
			br.close();
		} catch (Exception e) {
			throw new RuntimeException("File cannot be read!", e);
		}
		
		return reservations;
	}
} 
