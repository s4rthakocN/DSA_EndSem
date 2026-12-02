import java.util.*;

class deque {
    int[] arr;
    int rear;
    int front;
    int size;
    int capacity;

    deque(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        this.front = -1;
        this.rear = -1;
        this.size = 0;
    }

    void insertAtFirst(int data) {
        if (size == capacity) {
            System.out.println("queue is full");
            return;
        }
        if (size == 0) {
            front = 0;
            rear = 0;
        }
        else {
            front = (front - 1 + capacity) % capacity;
        }
        arr[front] = data;
        size++;
    }
    void insertAtEnd(int data) {
        if(size == capacity) {
            System.out.println("queue is full");
            return;
        }

        if (size == 0) {
            front = 0;
            rear = 0;
        }
        else {
            rear = (rear + 1) % capacity;
        }
        arr[rear] = data;
        size++;
    }
    int deleteFront() {
        if (size == 0) {
            System.out.println("queue is empty");
            return -1;
        }
        int deleted = arr[front];
        if (size == 1) {
            front = -1;
            rear = -1;
        }
        else  {
            front = (front + 1) % capacity;
        }
        size--;
        return deleted;
    }

    int deleteRear() {
        if (size == 0) {
            System.out.println("deque is empty");
            return -1;
        }
        int deleted = arr[rear];

        if (size == 1) {
            front = -1;
            rear = -1;
        }
        else {
            rear = (rear - 1 + capacity) % capacity;
        }
        size--;
        return deleted;
    }
    void display() {
        if (size == 0) {
            System.out.println("Empty");
            return;
        }
        int i = front;
        for (int j = 0; j < size; j++) {
            System.out.print(arr[i] + " ");
            i = (i + 1) % capacity;
        }
    }
}

public class dequeUsingArray {
    public static void main(String[] args) {
        deque dq = new deque(10);

        dq.insertAtEnd(20);
        dq.insertAtFirst(10);
        dq.insertAtEnd(40);
        dq.insertAtFirst(30);

        System.out.println(dq.deleteFront());
        System.out.println(dq.deleteRear());

        dq.display();
    }
}
