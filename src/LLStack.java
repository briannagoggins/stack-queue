import java.util.LinkedList;

public class LLStack<T> implements StackInterface<T>{
LinkedList<T> myLL = new LinkedList<>();
    @Override
    public void push(T item) {
        myLL.addFirst(item);
    }

    @Override
    public T pop() {

        return myLL.removeFirst();
    }

    @Override
    public T peek() {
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
