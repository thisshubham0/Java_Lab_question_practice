import java.util.Scanner;

class Node {
  int val;
  Node next;
  Node prev;

  Node(int val) {
    this.val = val;
    this.next = null;
    this.prev = null;
  }
}

public class quest_5 {

  // Reverse Doubly Linked List
  static Node reverseDLL(Node head) {

    Node current = head;
    Node newHead = null;

    while (current != null) {

      Node temp = current.prev;

      current.prev = current.next;
      current.next = temp;

      newHead = current;

      current = current.prev;
    }

    return newHead;
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    Node head = null;
    Node tail = null;

    for (int i = 0; i < n; i++) {

      int value = sc.nextInt();

      Node newNode = new Node(value);

      if (head == null) {
        head = newNode;
        tail = newNode;
      } else {
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
      }
    }

    head = reverseDLL(head);

    Node temp = head;

    while (temp != null) {

      System.out.print(temp.val);

      if (temp.next != null) {
        System.out.print(" ");
      }

      temp = temp.next;
    }

    System.out.println();

    temp = head;

    while (temp != null && temp.next != null) {
      temp = temp.next;
    }

    while (temp != null) {

      System.out.print(temp.val);

      if (temp.prev != null) {
        System.out.print(" ");
      }

      temp = temp.prev;
    }

    System.out.println();

    sc.close();
  }
}