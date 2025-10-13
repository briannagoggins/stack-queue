import java.util.LinkedList;

public class LLQueue<T> implements QueueInterface<T>{
    LinkedList<T> myLL = new LinkedList<>();
    @Override
    public void enqueue(T item) {
        myLL.addLast(item);
    }

    @Override
    public T dequeue() {
        return myLL.removeFirst();
    }

    @Override
    public T front() {
        return myLL.getFirst();
    }

    @Override
    public boolean isEmpty() {
        return myLL.isEmpty();
    }

    @Override
    public int size() {
        return myLL.size();
    }

    @Override
    public void clear() {
        myLL.clear();
    }
}
