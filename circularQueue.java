import java.util.*;

class circQ {
    int[] arr;
    int front;
    int rear;
    int size;

    circQ(int capacity) {
        arr = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    void enq(int data) {
        if (size == arr.length) {
            System.out.println("queue is full");
            return;
        }
        rear = (rear + 1) % arr.length;
        arr[rear] = data;
        size++;
    }

    int deq() {
        if (size == 0) {
            System.out.println("queue is empty");
            return -1;
        }
        int removed = arr[front];

        front = (front + 1) % arr.length;
        size--;
        return removed;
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
        if (size == 0) {
            System.out.println("queue is empty");
            return;
        }
        for (int i = 0; i < size; i++) {
            int index = (front + i) % arr.length;
            System.out.println(arr[index]);
        }
    }
}

public class circularQueue {
    public static void main(String[] args) {
        circQ cq = new circQ(10);
        cq.enq(10);
        cq.enq(20);
        cq.enq(30);
        cq.deq();
        cq.deq();
        cq.deq();
        cq.enq(10);
        System.out.println(cq.peek());

    }
}
