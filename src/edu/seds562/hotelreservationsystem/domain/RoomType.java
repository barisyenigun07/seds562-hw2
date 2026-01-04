package edu.seds562.hotelreservationsystem.domain;

public enum RoomType {
	SINGLE,
	DOUBLE,
	SUITE,
	DELUXE;
	
	public static RoomType fromText(String s) {
		if (s == null) throw new IllegalArgumentException("RoomType text is null");

	    String t = s.trim().toUpperCase();

	    t = t.replace('İ', 'I');   
	    t = t.replace('ı', 'I');   

	    t = t.replace("\uFEFF", "");

	    return RoomType.valueOf(t);
	}
}
