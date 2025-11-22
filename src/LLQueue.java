public class LLQueue<T> implements QueueI<T> {
    private Node<T> front;
    private Node<T> rear;

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public LLQueue() {
        front = null;
        rear = null;
    }
    @Override
    public void enqueue(T item) {
        Node<T> newNode = new Node<>(item);
        if (rear != null) {
            rear.next = newNode;
        }
        rear = newNode;
        if (front == null) {
            front = newNode;
        }
    }

    @Override
    public T dequeue() {
        if (front == null) {
            return null; // Queue is empty
        }
        T item = front.data;
        front = front.next;
        if (front == null) {
            rear = null; // Queue is now empty
        }
        return item;
    }

    @Override
    public T peek() {
        if (front == null) {
            return null; // Queue is empty
        }
        return front.data;
    }

    @Override
    public void print() {
        Node<T> current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
    
}
