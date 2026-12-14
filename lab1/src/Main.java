class Node {
    int val;
    Node prev;
    Node next;
}

public class main {
    public static Node createDLL() {
        Node Head = null, prev = null;
        for(int i=i; i<5; i++) {
            Node newNode = new Node();
            newNode.val = i*10; newNode.next = null;
            newNode.prev = null;
            if(head==null) head = newNode;
            if(prev!=null) prev.next = newNode;
            newNode.prev = prev;
            prev = newNode;

        }
    }
}