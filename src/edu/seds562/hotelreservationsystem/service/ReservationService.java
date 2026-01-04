package edu.seds562.hotelreservationsystem.service;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

import edu.seds562.hotelreservationsystem.adt.List;
import edu.seds562.hotelreservationsystem.adt.Queue;
import edu.seds562.hotelreservationsystem.adt.Stack;
import edu.seds562.hotelreservationsystem.domain.Reservation;
import edu.seds562.hotelreservationsystem.domain.Room;
import edu.seds562.hotelreservationsystem.domain.RoomType;

public class ReservationService {
	private final Map<RoomType, Stack<Room>> roomPiles = new EnumMap<>(RoomType.class);
	private final Map<RoomType, Queue<Reservation>> waitingLines = new EnumMap<>(RoomType.class);
	
	private final List<Room> bookedRooms = new List<>();
	
	public ReservationService() {
		for (RoomType t : RoomType.values()) {
			roomPiles.put(t, new Stack<>());
			waitingLines.put(t, new Queue<>());
		}
		initRooms();
	}
	
	private void initRooms() {
		createRooms(RoomType.SINGLE, 1);
		createRooms(RoomType.DOUBLE, 6);
		createRooms(RoomType.SUITE, 11);
		createRooms(RoomType.DELUXE, 16);
	}
	
	private void createRooms(RoomType type, int startNo) {
		Stack<Room> stack = roomPiles.get(type);
		for (int i = startNo + 4; i >= startNo; i--) {
			stack.push(new Room(i, type, true));
		}
	}
	
	public void printPiles(String title) {
		System.out.println("=== " + title + " ===");
		for (RoomType t : RoomType.values()) {
			System.out.println(t + " pile: " + roomPiles.get(t));
		}
		System.out.println();
	}
	
	public void printWaitingLines(String title) {
		System.out.println("=== " + title + " ===");
		for (RoomType t : RoomType.values()) {
			System.out.println(t + " waiting line: " + waitingLines.get(t));
		}
		System.out.println();
	}
	
	public void processReservationsFirstPass(List<Reservation> reservations) {
		for (int i = 1; i <= reservations.getLength(); i++) {
			Reservation reservation = reservations.get(i);
			RoomType type = reservation.getRoomType();
			Stack<Room> pile = roomPiles.get(type);
			
			if (pile.isEmpty()) {
				waitingLines.get(type).enqueue(reservation);
			}
			
			else {
				Room room = pile.pop();
				room.setAvailable(false);
				bookedRooms.add(room);
			}
		}
	}
	
	public void makeBookedOddRoomsAvailable() {
		List<Room> stillBooked = new List<>();
		
		for (int i = 1; i <= bookedRooms.getLength(); i++) {
			Room room = bookedRooms.get(i);
			if (room.getRoomNumber() % 2 == 1) {
				room.setAvailable(true);
				reinsertAvailableRoom(room);
			}
			else {
				stillBooked.add(room);
			}
		}
		
		bookedRooms.clear();
		bookedRooms.addAll(stillBooked);
	}
	
	private void reinsertAvailableRoom(Room room) {
		Stack<Room> pile = roomPiles.get(room.getRoomType());
		List<Room> temp = new List<>();
		
		while (!pile.isEmpty()) {
			temp.add(pile.pop());
		}
		
		temp.add(room);
		Room[] tempArr = temp.toArray(new Room[0]);
		Arrays.sort(tempArr, (a, b) -> Integer.compare(b.getRoomNumber(), a.getRoomNumber()));
		
		for (Room r : tempArr) {
			pile.push(r);
		}
	}
	
	public void processWaitingLineSecondPass() {
		for (RoomType type : RoomType.values()) {
			Queue<Reservation> q = waitingLines.get(type);
			Stack<Room> pile = roomPiles.get(type);
			
			while (!q.isEmpty() && !pile.isEmpty()) {
				Reservation r = q.dequeue();
				Room room = pile.pop();
				room.setAvailable(false);
				bookedRooms.add(room);
			}
		}
	}
	
	public void printFinalRoomLists() {
		List<Room> availableRooms = new List<>();
		List<Room> unavailableRooms = new List<>();
		
		for (RoomType t : RoomType.values()) {
			Stack<Room> pile = roomPiles.get(t);
			List<Room> temp = new List<>();
			
			while (!pile.isEmpty()) {
				temp.add(pile.pop());
			}
			
			for (int i = temp.getLength(); i >= 1; i--) pile.push(temp.get(i));
			
			availableRooms.addAll(temp);
		}
		
		unavailableRooms.addAll(bookedRooms);
		
		System.out.println("*********************************");
		System.out.println("Unavailable Rooms");
		System.out.println("*********************************");
		for (Room r : unavailableRooms.toArray(new Room[0])) System.out.println(r);
		
		System.out.println("*********************************");
		System.out.println("Available Rooms");
		System.out.println("*********************************");
		for (Room r : availableRooms.toArray(new Room[0])) System.out.println(r);
	}
}
