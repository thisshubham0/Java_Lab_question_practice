import java.util.*;

class Node{
    int val;
    Node next;
    Node prev;
}
public class quest2{
    public static void main(String[] args){
        //quest1 - Create A doubly linked list
        int n = 5;
        Node head = null;
        Node tail = null;
        for(int i=0;i<n;i++){Node newNode = new Node();
            newNode.val = i*10;
            newNode.next = null;
            newNode.prev = null;
            System.out.print(newNode.val + "->");

            if(head == null)
                head = newNode;
            newNode.prev = prev;
            if(prev != null)
                prev.next = newNode;
            prev = newNode;
        }

        // quest2 - Insert Node at the beggining
        //create new Node.
        Node newNode = new Node();
        newNode.next = head;
        newNode.prev = null;
        head.prev = newNode;
        head = newNode;
    }

}