package edu.seds562.hotelreservationsystem.adt;

public interface IQueue<T> {
	void enqueue(T entry);
	T dequeue();
	T peek();
	boolean isEmpty();
}
