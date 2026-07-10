public class LinkedListImplementation {

    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    public static class queuell{
        Node head=null;
        Node tail = null;
        int size=0;

        public void add(int x){
            Node temp = new Node(x);
            if(size==0){
                head=tail=temp;
            }else{
                tail.next=temp;
                tail=temp;
            }
            size++;
        }

        public int peek(){
            if(size==0){
                System.out.println("Queue is empty.");
                return -1;
            }
            return head.val;
        }

        public int remove(){
            if(size==0){
                System.out.println("Queue is empty.");
                return -1;
            }
            int x=head.val;
            head=head.next;
            size--;
            return x;
        }

        public void display(){
            if(size==0){
                System.out.println("Queue is empty.");
                return;
            }
            Node temp=head;
            while(temp!=null)
            {
                System.out.print(temp.val+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        
        public boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
    }
    public static void main(String[] args) {
        queuell q = new queuell();
        q.display();
        q.add(5);
        q.add(15);
        q.add(25);
        q.add(35);
        q.add(45);
        q.display();
        System.out.println(q.peek());
        System.out.println(q.isEmpty());
    }
}
