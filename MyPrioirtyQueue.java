package myQueue;

public class MyPrioirtyQueue<E extends Comparable<E>> {
	@SuppressWarnings("hiding")
	private class Node<E extends Comparable<E>> {
		private E data;
		private int importance;

		public Node(E data, int importance) {
			this.data = data;
			this.importance = importance;
		}
	}

	private Node<E>[] queue;
	private int size;
	private int capacity;
	private int completedTasks;
	private boolean canAdd;
	private final int DEF_CAP = 10;

	@SuppressWarnings("unchecked")
	public MyPrioirtyQueue(boolean canAdd) {
		this.capacity = DEF_CAP;
		this.canAdd = canAdd;
		queue = (Node<E>[]) new Node[capacity];
	}

	@SuppressWarnings("unchecked")
	public MyPrioirtyQueue(int capacity) {
		if (capacity <= 0) {
			throw new IllegalArgumentException("Invalid capacity value");
		}
		this.capacity = capacity;
		this.canAdd = false;
		this.queue = (Node<E>[]) new Node[capacity];
	}

	@SuppressWarnings("unchecked")
	public MyPrioirtyQueue(int capacity, boolean canAdd) {
		if (capacity <= 0) {
			throw new IllegalArgumentException("Invalid capacity value");
		}
		this.capacity = capacity;
		this.canAdd = canAdd;
		this.queue = (Node<E>[]) new Node[capacity];
	}

	@SuppressWarnings("unchecked")
	private void realicate() {
		int newCapacity = capacity * 2;
		Node<E>[] newQueue = (Node<E>[]) new Node[newCapacity];
		for (int i = 0; i < size; i++) {
			newQueue[i] = queue[i];
		}
		queue = newQueue;
		capacity = newCapacity;
	}

	public boolean offer(E data, int importance) {
		Node<E> newNode = new Node<E>(data, importance);
		if (size == capacity) {
			if (!canAdd)
				return false;
			realicate();
		}
		//
		int key = size;
		queue[key] = newNode;
		while (key > 0) {
			swap(key-1,key);
			key--;
		}
		size++;
		return true;
	}

	public void setCanAdd(boolean canAdd) {
		this.canAdd = canAdd;
	}
	private void swap(int i, int j) {
		Node<E> a = queue[i];
		Node<E> b = queue[j];
		if (a.importance > b.importance) {
			queue[i] = b;
			queue[j] = a;
		}
	}
	public E pop() {
		if(size==0) {
			return null;
		}
		this.completedTasks++;
		E removed = (E)queue[0].data;
		queue[0] = null;
		int i = 1;
		while(i<size) {
			queue[i-1] = queue[i];
			i++;
		}
		queue[i-1]=null;
		size--;
		return removed;
		
	}
	public boolean isEmpty() {
		return size==0;
	}
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for(int i = 0;i<size;i++) {
			sb.append(queue[i].data).append(" ").append(queue[i].importance);
			if(i<size-1) {
				sb.append("\n");
			}
		}
		return sb.toString();
	}
	public int size() {
		return size;
	}
	public int capacity() {
		return capacity;
	}
	public int completedTasks() {
		return this.completedTasks;
	}
}
