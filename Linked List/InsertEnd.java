
public class InsertEnd {

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static class linkedlist {
        Node head = null;
        Node tail = null;
        int size=0;
        void inseratend(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
            } else {
                tail.next = temp;
            }
            tail = temp;
            size++;
        }

        void insertAtStart(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
            size++;
        }

        void insertAt(int idx, int val)
        {
            Node  t =new Node(val);
            Node temp = head;
            if(idx==size)
            {
                inseratend(val);
                return;
            }
            else if(idx==0)
            {
                insertAtStart(val);
                return;
            }

            for (int i = 1; i <= idx-1; i++) {
                temp = temp.next;
            }
            t.next =temp.next;
            temp.next=t;
            size++;
        }

        int getAt(int idx)
        {
            Node temp=head;
            for (int i = 0; i < idx; i++) {
                temp = temp.next;
            }
            return temp.data;
        }

        void deleteAt(int idx)
        {
            if(idx==0)
            {
                head=head.next;
                size--;
                return;
            }
            Node temp=head;
            for (int i = 0; i <idx-1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            tail=temp;
            size--;
        }
        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        }

    }



    public static void main(String[] args) {
        linkedlist list = new linkedlist();
        list.inseratend(1);
        list.inseratend(5);
        // list.display();
        System.out.println();
        System.out.println(list.size);

        list.inseratend(15);
        // list.display();
        System.out.println();
        list.insertAtStart(25);
        list.display();
        System.out.println();

        list.insertAt(2,10);
        list.display();
        System.out.println();

        System.out.println(list.getAt(0));

        list.deleteAt(0);
        list.display();
    }
}