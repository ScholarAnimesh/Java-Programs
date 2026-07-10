package Doubly;

public class First {

    public static class Node{
        int val;
        Node prev;
        Node next;
        Node(int val){
            this.val=val;
        }
    }

    public static void display(Node head)
    {
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(12);
        Node c = new Node(8);
        Node d = new Node(5);
        Node e = new Node(25);
        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=d;
        d.prev=c;
        d.next=e;
        e.prev=d;
        e.next=null;

        display(a);
    }
}
