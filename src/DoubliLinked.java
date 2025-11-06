
/*public class DoubliLinked {
    public static class Node {
        int val;
        Node next;
        Node prev;
        Node head = null;

        Node(int val) {
            this.val = val;
        }
    }
        public static void Display(Node head) {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.val + " ");
                temp = temp.next;

            }
           // Display(head);
        }
            public static Node insertAtHead(Node head){
Node t=new Node(45);


    t.next=head;
    head.prev=t;
    head=t;
    return head;
  //  t.prev=head;

            }
            public static Node insertatTail(Node tail){
        Node a=new Node(45);
        tail.next=a;
        a.prev=tail;
        tail=a;
        return tail;
            }
           // insert at any index
    public static Node insertAtAnyIndex(Node head,int idx,int x){
        Node t=new Node(x);
        Node temp=head;
       // while(temp!=null) {
            temp.next.prev = t;
            t.next = temp.next;
            temp.next = t;
            t.prev = temp;

        return head;

    }
    public static Node delete(Node head ,int x){
        if(head==null&&head.next==null) return null;
        Node t=new Node(100);
        Node temp=head;
       // while(temp!=null) {
           // temp.next = t
            // temp.next.prev = t;
            temp.next = temp.next.next;
            //temp.next=t;
            temp.next.prev = temp;
      //  }

return head;
    }



        public static void main(String[] args) {
//Node a=new Node(23);
            Node a=new Node(8);
            Node b=new Node(7);
            Node c=new Node(5);
            Node e=new Node(3);
            Node f=new Node(2);
a.next=b;
b.prev=a;
b.next=c;
c.prev=b;
c.next=e;
e.prev=c;
e.next=f;
f.prev=e;
Display(a);
            System.out.println();
// Node newhead=insertAtHead(a);
//Display(newhead);
//insertatTail(f);
//Display(e);
            //System.out.println();
            insertAtAnyIndex(a,2,78);
            //Display(a);
           Node delete = delete(a,3);
            Display(delete);




        }

    }

 */
//CIRCULAR LINKED LIST


