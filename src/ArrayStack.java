

public class ArrayStack<T> implements StackInterface<T>{

//the array
private Object[] arr;

//temp variable to help create a larger array (temp prints old array in here )
private Object[] bigArray;

//variable to track the top of the stack
private int topStack;


//constructor to make array
public ArrayStack(){
    arr = new Object[10];
    topStack = -1;
}

    @Override
    public void push(T item) {

        //doubles size of array if current array is full and copies it into a new array
        if(topStack + 1 == arr.length){
         bigArray = new Object[arr.length * 2];

            //makes sure all items are coped into the new array in the same spot
            for(int i=0; i<= topStack; i++){
                bigArray[i] = arr[i];
            }
            //copies larger array back into origional one
            arr = bigArray;
        }

        topStack = topStack+1;
       arr[topStack] = item;

    }

    @Override
    //removes item at top of stack and returns it
    public T pop() {
        //-1 means its empty and there is no top
        if(topStack == -1){
            return null;
        }
       T value = (T) arr[topStack];
        arr[topStack] = null;
        topStack = topStack-1;
        return value;
    }


    //just looks and returns item at top of stack
    @Override
    public T peek() {
    if(topStack == -1){
        return null;
    }
    //returns item at the top of the stack
     return (T) arr[topStack];
    }

    @Override
    public boolean isEmpty() {
        if (topStack == -1) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int size() {
        return topStack + 1;
        //top stack tracks indexes of how many things are in the stack
        // , and we add one cause indexes start at 0
    }

    @Override
    public void clear() {

    //goes through whole array and sets every index to null to clear stack
        for (int i = 0; i<= topStack; i++){
            arr[i] = null;
        }
        topStack = -1;
    }
}
