class Node{
    int val;
    Node next;
    Node prev;
}
public class quest_1{
    public static void main(String[]args){
        int n = 5;
        Node head = null, prev = null;
        for(int i = 1; i <= n; i++){
            Node newNode = new Node();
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
    }
}