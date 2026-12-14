class Node {
    int val;
    Node next;
    Node prev;
}

public class quest_8 {

    // Create Doubly Linked List
    public static Node createDLL() {

        Node head = null;
        Node tail = null;

        for (int i = 1; i < 10; i++) {

            Node newNode = new Node();
            newNode.val = i;
            newNode.next = null;
            newNode.prev = null;

            if (head == null) {
                head = newNode;
            }

            if (tail != null) {
                tail.next = newNode;
            }

            newNode.prev = tail;
            tail = newNode;
        }

        return head;
    }

    static Node insertKth(Node head, int k) {

        if (k <= 0) {
            return head;
        }

        Node temp = head;
        int count = 1;

        while (temp != null && count < k) {
            temp = temp.next;
            count++;
        }

        if (temp == null) {
            return head;
        }

        Node newNode = new Node();
        newNode.val = 100;

        newNode.next = temp;
        newNode.prev = temp.prev;

        if (temp.prev == null) {
            head = newNode;
        } else {
            temp.prev.next = newNode;
        }

        temp.prev = newNode;

        return head;
    }

    public static void main(String[] args) {

        Node head = createDLL();

        head = insertKth(head, 3);

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
}