package edu.seds562.hotelreservationsystem.adt;

public interface IList<T> {
	void add(T entry);
	void add(int position, T entry);
	void addAll(IList<T> other);
	T remove(int position);
	T get(int position);
	void clear();
	T replace(int position, T entry);
	T[] toArray(T[] a);
	boolean contains(T entry);
	int getLength();
	boolean isEmpty();
}
