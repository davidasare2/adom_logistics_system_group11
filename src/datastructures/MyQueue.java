package datastructures;

public class MyQueue {
    public MyLinkedList list;

    public MyQueue() {
        list = new MyLinkedList();
    }

    public void enqueue(Object item) {
        list.addLast(item);
    }

    public Object dequeue() {
        if (isEmpty()) {
            return null;
        }
        Object item = list.getFirst();
        list.removeFirst();
        return item;
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public Object find(String id) {
        return list.find(id);
    }

    @Override
    public String toString() {
        return list.toString();
    }
}