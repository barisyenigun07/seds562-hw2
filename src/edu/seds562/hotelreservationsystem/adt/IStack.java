package edu.seds562.hotelreservationsystem.adt;

public interface IStack<T> {
	void push(T entry);
	T peek();
	T pop();
	boolean isEmpty();
}
