public class ArrayQueue<T> implements QueueInterface<T>{
private Object[] arr = new Object[10];
private int first = 0;
private int end = -1; //last index in the array
   private int size = 0;
   private Object[] bigOne;





    @Override
    public void enqueue(T item) {
    if (size == arr.length){
        bigOne = new Object[arr.length *2];

        for (int i=0; i< size; i++){

            //modulo returns the remainder so it allows us to go back to one and keep going through the array as much as we want
            int index = (first + i) % arr.length;
            bigOne[i] = arr[index];
        }
        //recopies larger array back into origional one so rest of code works
        arr = bigOne;
        first = 0;

        //since indexes start at 0 we need to subtract one
        end = size - 1;
    }
        end = (end + 1) % arr.length;
        arr[end] = item;
        size++;
    }

    @Override
    public T dequeue() {
        if(size ==0){
            return null;
        }

        //casts front value as T so we can use it as a generic
       T value = (T) arr[first];
        arr[first] = null;

        //part of the cirular array - wraps back around
        first = (first +1)% arr.length;
        size--;

        return value;
    }

    @Override
    public T front() {
        if (size == 0) {
            return null;

        } else {
            return (T) arr[first];
        }
    }

    @Override
    public boolean isEmpty() {
        if(size == 0) {
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {

        //goes through whole circular array and sets it all to null to clear out queue
for(int i = 0; i<size; i++){
    int index = (first +i) % arr.length;
    arr[index] = null;
}
first = 0;
end = -1;
size = 0;

    }
}
