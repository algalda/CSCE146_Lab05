public interface QueueI<T> {
    public void enqueue(T item);
    public T dequeue();
    public T peek();
    public void print();
}
