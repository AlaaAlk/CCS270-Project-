public class ArrayStack<T>{
    private T[] stack;
    private int top;
    private int capacity;

    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity){
        this.capacity = capacity;
        stack = (T[]) new Object[capacity];
        top = -1;
    }

    public void push(T item){
        if (isFull()){
            throw new RuntimeException("Stack is full");
        }
        top++;
        stack[top] = item;
    }

    public T pop(){
        if (isEmpty()){
            throw new RuntimeException("Stack is empty");
        }
        T item = stack[top];
        stack[top] = null;
        top--;
        return item;
    }

    public T peek(){
        if (isEmpty()){
            throw new RuntimeException("Stack is empty");
        }
        return stack[top];
    }

    public boolean isEmpty(){
        return top == -1;
    }

    public boolean isFull(){
        return top == capacity - 1;
    }

    public int size(){
        return top + 1;
    }

    @Override
    public String toString(){
        if (isEmpty()){
            return "[]";
        }

        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i <= top; i++){
            result.append(stack[i]);

            if (i < top){
                result.append(", ");
            }
        }

        result.append("]");
        return result.toString();
    }
}
