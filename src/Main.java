
import java.util.Scanner;

// Linked List Node
class Node {
    int ticketID;
    String customerName;
    String issue;
    int priority;
    String status;
    Node next;

    Node(int id, String name, String issue, int priority) {
        this.ticketID = id;
        this.customerName = name;
        this.issue = issue;
        this.priority = priority;
        this.status = "Pending";
        this.next = null;
    }
}

// Circular Queue
class Queue {
    Node[] tickets = new Node[100];
    int front = 0;
    int rear = -1;
    int count = 0;

    boolean isEmpty() {
        return count == 0;
    }

    boolean isFull() {
        return count == tickets.length;
    }

    boolean enqueue(Node ticket) {
        if (isFull()) {
            System.out.println("Queue is full!");
            return false;
        }

        rear = (rear + 1) % tickets.length;
        tickets[rear] = ticket;
        count++;
        return true;
    }

    Node dequeue() {
        if (isEmpty()) {
            return null;
        }

        Node ticket = tickets[front];
        tickets[front] = null;
        front = (front + 1) % tickets.length;
        count--;
        return ticket;
    }

    void remove(int id) {
        int size = count;

        for (int i = 0; i < size; i++) {
            Node ticket = dequeue();

            if (ticket.ticketID != id) {
                enqueue(ticket);
            }
        }
    }

    void displayQueue() {
        if (isEmpty()) {
            System.out.println("No normal pending tickets.");
            return;
        }

        for (int i = 0; i < count; i++) {
            int index = (front + i) % tickets.length;
            Main.printTicket(tickets[index]);
        }
    }
}

// Priority Queue
class PriorityQueue {
    Node[] tickets = new Node[100];
    int count = 0;

    boolean enqueuePriority(Node ticket) {
        if (count == tickets.length) {
            System.out.println("Priority queue is full!");
            return false;
        }

        int i = count - 1;

        while (i >= 0 &&
                tickets[i].priority > ticket.priority) {
            tickets[i + 1] = tickets[i];
            i--;
        }

        tickets[i + 1] = ticket;
        count++;
        return true;
    }

    Node dequeuePriority() {
        if (count == 0) {
            return null;
        }

        Node ticket = tickets[0];

        for (int i = 0; i < count - 1; i++) {
            tickets[i] = tickets[i + 1];
        }

        count--;
        tickets[count] = null;
        return ticket;
    }

    void remove(int id) {
        for (int i = 0; i < count; i++) {
            if (tickets[i].ticketID == id) {

                for (int j = i; j < count - 1; j++) {
                    tickets[j] = tickets[j + 1];
                }

                count--;
                tickets[count] = null;
                return;
            }
        }
    }

    void displayPriorityQueue() {
        if (count == 0) {
            System.out.println("No priority tickets.");
            return;
        }

        for (int i = 0; i < count; i++) {
            Main.printTicket(tickets[i]);
        }
    }
}

// Stack
class Stack {
    Node[] tickets = new Node[100];
    int top = -1;

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == tickets.length - 1;
    }

    boolean push(Node ticket) {
        if (isFull()) {
            System.out.println("Stack is full!");
            return false;
        }

        top++;
        tickets[top] = ticket;
        return true;
    }

    Node pop() {
        if (isEmpty()) {
            return null;
        }

        Node ticket = tickets[top];
        tickets[top] = null;
        top--;
        return ticket;
    }

    void remove(int id) {
        for (int i = top; i >= 0; i--) {
            if (tickets[i].ticketID == id) {

                for (int j = i; j < top; j++) {
                    tickets[j] = tickets[j + 1];
                }

                tickets[top] = null;
                top--;
                return;
            }
        }
    }

    void displayStack() {
        if (isEmpty()) {
            System.out.println("No resolved tickets.");
            return;
        }

        for (int i = top; i >= 0; i--) {
            Main.printTicket(tickets[i]);
        }
    }
}

public class Main {

    // Insert into Linked List
    static Node insertAtFront(Node head, Node newNode) {
        newNode.next = head;
        return newNode;
    }

    // Search Linked List
    static Node searchTicket(Node head, int id) {
        Node curr = head;

        while (curr != null) {
            if (curr.ticketID == id) {
                return curr;
            }

            curr = curr.next;
        }

        return null;
    }

    // Delete from Linked List
    static Node deleteTicket(Node head, int id) {
        if (head == null) {
            return null;
        }

        if (head.ticketID == id) {
            return head.next;
        }

        Node curr = head;

        while (curr.next != null) {
            if (curr.next.ticketID == id) {
                curr.next = curr.next.next;
                return head;
            }

            curr = curr.next;
        }

        return head;
    }

    // Display one ticket
    static void printTicket(Node ticket) {
        System.out.println("Ticket ID: " + ticket.ticketID);
        System.out.println("Customer: " + ticket.customerName);
        System.out.println("Issue: " + ticket.issue);
        System.out.println("Priority: " + ticket.priority);
        System.out.println("Status: " + ticket.status);
        System.out.println("--------------------");
    }

    // Display Linked List
    static void printList(Node head) {
        if (head == null) {
            System.out.println("No tickets available.");
            return;
        }

        Node curr = head;

        while (curr != null) {
            printTicket(curr);
            curr = curr.next;
        }
    }

    // Add ticket to appropriate queue
    static boolean addToQueue(Node ticket, Queue q,
                              PriorityQueue pq) {

        if (ticket.priority <= 2) {
            return pq.enqueuePriority(ticket);
        } else {
            return q.enqueue(ticket);
        }
    }

    // Process next ticket
    static void processTicket(Queue q, PriorityQueue pq,
                              Stack history) {

        if (history.isFull()) {
            System.out.println("Processing history is full!");
            return;
        }

        Node ticket;

        if (pq.count > 0) {
            ticket = pq.dequeuePriority();
        } else {
            ticket = q.dequeue();
        }

        if (ticket == null) {
            System.out.println("No pending tickets!");
            return;
        }

        ticket.status = "Resolved";
        history.push(ticket);

        System.out.println("Ticket " + ticket.ticketID
                + " resolved successfully!");
    }

    // Undo last resolution
    static void undoTicket(Queue q, PriorityQueue pq,
                           Stack history) {

        if (history.isEmpty()) {
            System.out.println("No operations to undo!");
            return;
        }

        Node ticket = history.tickets[history.top];

        if (addToQueue(ticket, q, pq)) {
            history.pop();
            ticket.status = "Pending";

            System.out.println("Ticket " + ticket.ticketID
                    + " restored to Pending!");
        }
    }

    // Update ticket status
    static void updateStatus(Node head, int id,
                             String status, Queue q,
                             PriorityQueue pq, Stack history) {

        Node ticket = searchTicket(head, id);

        if (ticket == null) {
            System.out.println("Ticket not found.");
            return;
        }

        if (ticket.status.equals(status)) {
            System.out.println("Ticket already has this status.");
            return;
        }

        if (status.equals("Resolved")) {
            if (history.push(ticket)) {
                q.remove(id);
                pq.remove(id);
                ticket.status = "Resolved";
                System.out.println("Status updated successfully.");
            }
        } else {
            if (addToQueue(ticket, q, pq)) {
                history.remove(id);
                ticket.status = "Pending";
                System.out.println("Status updated successfully.");
            }
        }
    }

    // Read numerical input
    static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.nextLine();
        }

        int number = sc.nextInt();
        sc.nextLine();
        return number;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node head = null;
        Queue q = new Queue();
        PriorityQueue pq = new PriorityQueue();
        Stack history = new Stack();

        int nextID = 101;
        int choice;

        do {
            System.out.println("\n===== CUSTOMER SUPPORT SYSTEM =====");
            System.out.println("1. Create new ticket");
            System.out.println("2. Display all tickets");
            System.out.println("3. Search for a ticket");
            System.out.println("4. Delete a ticket");
            System.out.println("5. Update ticket status");
            System.out.println("6. Display normal queue");
            System.out.println("7. Display priority queue");
            System.out.println("8. Process next ticket");
            System.out.println("9. Undo last resolution");
            System.out.println("10. Display resolved history");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {

                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter issue: ");
                    String issue = sc.nextLine();

                    System.out.print("Priority (1-High, 2-Medium, 3-Low): ");
                    int priority = readInt(sc);

                    if (priority < 1 || priority > 3) {
                        System.out.println("Invalid priority.");
                        break;
                    }

                    Node newTicket = new Node(nextID, name,
                            issue, priority);

                    if (addToQueue(newTicket, q, pq)) {
                        head = insertAtFront(head, newTicket);
                        System.out.println("Ticket created successfully.");
                        System.out.println("Your ticket ID: " + nextID);
                        nextID++;
                    }
                    break;

                case 2:
                    printList(head);
                    break;

                case 3:
                    System.out.print("Enter ticket ID: ");
                    int searchID = readInt(sc);

                    Node result = searchTicket(head, searchID);

                    if (result != null) {
                        printTicket(result);
                    } else {
                        System.out.println("Ticket not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ticket ID to delete: ");
                    int deleteID = readInt(sc);

                    if (searchTicket(head, deleteID) != null) {
                        head = deleteTicket(head, deleteID);
                        q.remove(deleteID);
                        pq.remove(deleteID);
                        history.remove(deleteID);

                        System.out.println("Ticket deleted successfully.");
                    } else {
                        System.out.println("Ticket not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter ticket ID: ");
                    int updateID = readInt(sc);

                    System.out.println("1. Pending");
                    System.out.println("2. Resolved");
                    System.out.print("Select status: ");

                    int statusChoice = readInt(sc);

                    if (statusChoice == 1) {
                        updateStatus(head, updateID, "Pending",
                                q, pq, history);
                    } else if (statusChoice == 2) {
                        updateStatus(head, updateID, "Resolved",
                                q, pq, history);
                    } else {
                        System.out.println("Invalid status.");
                    }
                    break;

                case 6:
                    q.displayQueue();
                    break;

                case 7:
                    pq.displayPriorityQueue();
                    break;

                case 8:
                    processTicket(q, pq, history);
                    break;

                case 9:
                    undoTicket(q, pq, history);
                    break;

                case 10:
                    history.displayStack();
                    break;

                case 11:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 11);

        sc.close();
    }
}
