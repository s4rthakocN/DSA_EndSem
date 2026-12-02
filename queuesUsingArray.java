import java.util.*;
class queue {
    int[] arr;
    int rear;
    int front;
    int size;

    queue(int capacity) {
        arr = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }
    void enqueue(int data) {
        if (size == arr.length) {
            System.out.println("overflow");
        }
        rear++;
        arr[rear] = data;
        size++;
    }
    int dequeue() {
        if (size == 0) {
            System.out.println("underflow");
            return -1;
        }
        int temp = arr[front];
        front++;
        size--;
        return temp;
    }

    int peek() {
        if (size == 0) {
            return -1;
        }
        return arr[front];
    }
    boolean isEmpty() {
        return size == 0;
    }
    void display() {
        for (int i = front; i <= rear; i++) {
            System.out.println(arr[i] + " ");
        }
    }
}
public class queuesUsingArray {
    public static void main(String[] args) {
        queue q = new queue(10);
        q.enqueue(10);
        q.enqueue(30);
        q.dequeue();
        q.peek();
        q.display();
    }
}
