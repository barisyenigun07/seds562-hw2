package edu.seds562.hotelreservationsystem.adt;

import java.lang.reflect.Array;
import java.util.Arrays;

public class List<T> implements IList<T> {
	private T[] list;
	private boolean initialized = false;
	private int numberOfEntries;
	private static final int DEFAULT_CAPACITY = 25;
	private static final int MAX_CAPACITY = 10000;
	
	public List(int initialCapacity) {
		if (initialCapacity < DEFAULT_CAPACITY) {
			initialCapacity = DEFAULT_CAPACITY;
		}
		else {
			checkCapacity(initialCapacity);
		}
		
		@SuppressWarnings("unchecked")
		T[] tempList = (T[]) new Object[initialCapacity];
		list = tempList;
		numberOfEntries = 0;
		initialized = true;
	}
	
	public List() {
		this(DEFAULT_CAPACITY);
	}
	
	private void checkCapacity(int capacity) {
		if (capacity > MAX_CAPACITY) {
			throw new IllegalArgumentException("Invalid capacity!");
		}
	}
	
	private void checkInitialization() {
		if (!initialized) {
			throw new IllegalStateException("List is not initialized properly!");
		}
	}
	
	private void ensureCapacity() {
		int capacity = list.length - 1;
		if (numberOfEntries >= capacity) {
			int newCapacity = 2 * capacity;
			checkCapacity(newCapacity);
			list = Arrays.copyOf(list, newCapacity + 1);
		}
	}

	private void makeRoom(int position) {
		assert (position >= 1) && (position <= numberOfEntries);
		
		int newIndex = position;
		int lastIndex = numberOfEntries;
		
		for (int index = lastIndex; index >= newIndex; index--) {
			list[index + 1] = list[index];
		}
	}
	
	private void removeGap(int position) {
		assert (position >= 1) && (position < numberOfEntries);
		
		int removedIndex = position;
		int lastIndex = numberOfEntries;
		
		for (int index = removedIndex; index < lastIndex; index++) {
			list[index] = list[index + 1];
		}
	}
	
	@Override
	public void add(T entry) {
		checkInitialization();
		list[numberOfEntries + 1] = entry;
		numberOfEntries++;
		ensureCapacity();
	}
	
	@Override
	public void add(int position, T entry) {
		checkInitialization();
		if ((position >= 1) && (position <= numberOfEntries)) {
			if (position <= numberOfEntries) {
				makeRoom(position);
			}
			list[position] = entry;
			numberOfEntries++;
			ensureCapacity();
		}
		else {
			throw new IndexOutOfBoundsException("Given position of add's new entry is out of bounds.");
		}
	}
	
	@Override
	public void addAll(IList<T> other) {
		checkInitialization();
		
		if (other == null || other.isEmpty()) {
			return;
		}
		
		for (int i = 1; i <= other.getLength(); i++) {
			add(other.get(i));
		}
		
	}

	@Override
	public T remove(int position) {
		checkInitialization();
		if ((position >= 1) && (position <= numberOfEntries)) {
			assert !isEmpty();
			T result = list[position];
			
			if (position < numberOfEntries) {
				removeGap(position);
			}
			numberOfEntries--;
			return result;
		}
		else {
			throw new IndexOutOfBoundsException("Illegal position given to remove operation.");
		}
	}

	@Override
	public T get(int position) {
		checkInitialization();
		
		if ((position >= 1) && (position <= numberOfEntries)) {
			assert !isEmpty();
			return list[position];
		}
		else {
			throw new IndexOutOfBoundsException("Illegal position given to get operation.");
		}
	}

	@Override
	public void clear() {
		while (!isEmpty()) {
			remove(1);
		}
	}

	@Override
	public T replace(int position, T entry) {
		checkInitialization();
		if ((position >= 1) && (position <= numberOfEntries)) {
			assert !isEmpty();
			T originalEntry = list[position];
			list[position] = entry;
			return originalEntry;
		}
		else {
			throw new IndexOutOfBoundsException("Illegal position given to replace operation.");
		}
	}

	@Override
	public T[] toArray(T[] a) {
		checkInitialization();
		
		if (a.length < numberOfEntries) {
			@SuppressWarnings("unchecked")
			T[] newArr = (T[]) Array.newInstance(a.getClass().getComponentType(), numberOfEntries);
			a = newArr;
		}
		
		for (int i = 1; i <= numberOfEntries; i++) {
			a[i - 1] = list[i];
		}
		
		if (a.length > numberOfEntries) {
			a[numberOfEntries] = null;
		}
		
		return a;
	}

	@Override
	public boolean contains(T entry) {
		checkInitialization();
		boolean found = false;
		int index = 1;
		
		while (!found && (index <= numberOfEntries)) {
			if (entry.equals(list[index])) {
				found = true;
			}
			index++;
		}
		return found;
	}

	@Override
	public int getLength() {
		return numberOfEntries;
	}

	@Override
	public boolean isEmpty() {
		return numberOfEntries == 0;
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("[");
		for (int i = 1; i <= numberOfEntries; i++) {
			sb.append(list[i]);
			if (i < numberOfEntries) {
				sb.append(",");
			}
		}
		sb.append("]");
		return sb.toString();
	}

}
