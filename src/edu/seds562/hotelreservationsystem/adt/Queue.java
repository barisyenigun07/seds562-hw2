package edu.seds562.hotelreservationsystem.adt;

public class Queue<T> implements IQueue<T> {
	private T[] queue;
	private int frontIndex;
	private int backIndex;
	private boolean initialized = false;
	private static final int DEFAULT_CAPACITY = 25;
	private static final int MAX_CAPACITY = 10000;
	
	public Queue() {
		this(DEFAULT_CAPACITY);
	}
	
	public Queue(int initialCapacity) {
		if (initialCapacity < DEFAULT_CAPACITY) {
			initialCapacity = DEFAULT_CAPACITY;
		}
		
		else {
			checkCapacity(initialCapacity);
		}
		
		@SuppressWarnings("unchecked")
		T[] tempQueue = (T[]) new Object[initialCapacity + 1];
		queue = tempQueue;
		frontIndex = 0;
		backIndex = -1;
		initialized = true;
	}
	
	private void checkCapacity(int capacity) {
		if (capacity > MAX_CAPACITY) {
			throw new IllegalArgumentException("Invalid capacity!");
		}
	}
	
	private void checkInitialization() {
		if (!initialized) {
			throw new IllegalStateException("Queue is not initialized properly!");
		}
	}
	
	private void ensureCapacity() {
		if (frontIndex == ((backIndex + 2) % queue.length)) {
			T[] oldQueue = queue;
			int oldSize = oldQueue.length;
			int newSize = 2 * oldSize;
			checkCapacity(newSize);
			
			@SuppressWarnings("unchecked")
			T[] tempQueue = (T[]) new Object[newSize];
			queue = tempQueue;
			for (int index = 0; index < oldSize - 1; index++) {
				queue[index] = oldQueue[frontIndex];
				frontIndex = (frontIndex + 1) % oldSize;
			}
			
			frontIndex = 0;
			backIndex = oldSize - 2;
		}
	}
	
	@Override
	public void enqueue(T entry) {
		checkInitialization();
		ensureCapacity();
		backIndex = (backIndex + 1) % queue.length;
		queue[backIndex] = entry;
	}
	@Override
	public T dequeue() {
		checkInitialization();
		if (isEmpty()) {
			throw new IllegalStateException("Queue is already empty!");
		}
		else {
			T front = queue[frontIndex];
			queue[frontIndex] = null;
			frontIndex = (frontIndex + 1) % queue.length;
			return front;
		}
	}
	@Override
	public T peek() {
		checkInitialization();
		if (isEmpty()) {
			throw new IllegalStateException("Queue is already empty!");
		}
		else {
			return queue[frontIndex];
		}
	}
	@Override
	public boolean isEmpty() {
		return frontIndex == ((backIndex + 1) % queue.length);
	}
	
	@Override
	public String toString() {
		checkInitialization();
		
		StringBuilder sb = new StringBuilder();
		sb.append("[");
		
		if (!isEmpty()) {
			int index = frontIndex;
			while (index != backIndex) {
				sb.append(queue[index]);
				sb.append(",");
				index = (index + 1) % queue.length;
			}
			sb.append(queue[backIndex]);
		}
		sb.append("]");
		return sb.toString();
	}
}
