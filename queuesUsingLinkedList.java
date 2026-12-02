import java.util.*;
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class queue1 {
    Node front;
    Node rear;

    void enq(int data) {
        Node newNode = new Node(data);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }
    int deq() {
        if (front == null) {
            System.out.println("queue empty");
            return -1;
        }
        int removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        return removed;
    }
    int peek() {
        if (front == null) {
            return -1;
        }
        return front.data;
    }
    boolean isEmpty() {
        return front == null;
    }
    void display() {
        Node temp = front;

        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }
}
public class queuesUsingLinkedList {
    public static void main(String[] args) {
        queue1 q1 = new queue1();
        q1.enq(10);
        q1.enq(30);
        System.out.println(q1.deq());
        System.out.println(q1.peek());
        q1.enq(90);
        q1.deq();
        System.out.println(q1.peek());
    }
}
