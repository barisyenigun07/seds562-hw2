package edu.seds562.hotelreservationsystem.adt;

import java.util.Arrays;
import java.util.EmptyStackException;

public class Stack<T> implements IStack<T> {
	private T[] stack;
	private int topIndex;
	private boolean initialized = false;
	private static final int DEFAULT_CAPACITY = 25;
	private static final int MAX_CAPACITY = 10000;
	
	public Stack() {
		this(DEFAULT_CAPACITY);
	}
	
	
	public Stack(int initialCapacity) {
		if (initialCapacity < DEFAULT_CAPACITY) {
			initialCapacity = DEFAULT_CAPACITY;
		}
		else {
			checkCapacity(initialCapacity);
		}
		
		@SuppressWarnings("unchecked")
		T[] tempStack = (T[]) new Object[initialCapacity];
		stack = tempStack;
		topIndex = -1;
		initialized = true;
	}
	
	private void checkInitialization() {
		if (!initialized) {
			throw new IllegalStateException("Stack is not initialized properly!");
		}
	}
	
	private void checkCapacity(int capacity) {
		if (capacity > MAX_CAPACITY) {
			throw new IllegalArgumentException("Capacity cannot exceed MAX_CAPACITY!");
		}
	}
	
	private void ensureCapacity() {
		if (topIndex == stack.length - 1) {
			int newLength = 2 * stack.length;
			checkCapacity(newLength);
			stack = Arrays.copyOf(stack, newLength);
		}
	}

	@Override
	public void push(T entry) {
		checkInitialization();
		ensureCapacity();
		stack[topIndex + 1] = entry;
		topIndex++;
		
	}

	@Override
	public T peek() {
		checkInitialization();
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		else {
			return stack[topIndex];
		}
	}

	@Override
	public T pop() {
		checkInitialization();
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		else {
			T top = stack[topIndex];
			stack[topIndex] = null;
			topIndex--;
			return top;
		}
	}

	@Override
	public boolean isEmpty() {
		return topIndex == -1;
	}
	
	@Override
	public String toString() {
		checkInitialization();
		
		StringBuilder sb = new StringBuilder();
		
		if (!isEmpty()) {
			for (int i = topIndex; i >= 0; i--) {
				sb.append(stack[i]);
				if (i > 0) {
					sb.append(", ");
				}
			}
		}
		return sb.toString();
	}

}
