import java.util.Scanner;

public class TotalMomentum {

    // Node class
    static class Node {
        int mass;
        int velocity;
        Node next;

        // Constructor
        Node(int mass, int velocity) {
            this.mass = mass;
            this.velocity = velocity;
            this.next = null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of nodes
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Create linked list
        for (int i = 0; i < n; i++) {

            int mass = sc.nextInt();
            int velocity = sc.nextInt();

            Node newNode = new Node(mass, velocity);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        // Calculate total momentum
        int totalMomentum = 0;

        Node current = head;

        while (current != null) {

            totalMomentum += current.mass * current.velocity;

            current = current.next;
        }

        System.out.println(totalMomentum);

        sc.close();
    }
}