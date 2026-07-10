public class First {

    public static void displayr(Node head){
        if(head==null) return;
        System.out.print(head.data+"->");
        displayr(head.next);
    }

    public static void displayreverse(Node head){
        if(head==null) return;
        displayreverse(head.next);
        System.out.print(head.data+"->");
    }

    public static void display(Node head)
    {
        Node temp = head;
        while(temp!=null)
        {
            System.out.print("->"+temp.data);
            temp=temp.next;
        }
    }

    public static int length(Node head){
        int count = 0;
        while(head!=null)
        {
            count++;
            head = head.next;
        }
        return count;
    }


    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(10);
        Node c = new Node(15);
        Node d = new Node(20);
        Node e = new Node(25);
        Node f = new Node(30);
        a.next = b;
        // System.out.println(a.next.data);
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        // display(a);
        // displayr(a);
        displayreverse(a);
        System.out.println();
        System.out.println(length(a));
    }
}