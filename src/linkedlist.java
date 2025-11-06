class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class linkedlist {

    // Function to insert at head
    /*static Node insertAtHead(Node head, int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        return newNode;  // Return new head
    }

     */
    /*
    static Node insertAtEnd(Node head,int val){
        Node a=new Node(val);
        Node temp=head;
        while(temp!=null&& temp.next!=null) {
            temp = temp.next;
        }
            temp.next=a;

        return head;
    }

     */
//delete a node
    static Node deleteNode(Node head,int key){
        if(head==null) return null;
        if(head.data==key) return head.next;
        Node temp=head;
        while(temp!=null&& temp.next!=null){

            if(temp.next!=null ){
                temp.next=temp.next.next;
            }
            temp=temp.next;
        }
        return head;
    }
    // Function to print linked list
    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node a = new Node(6);
        Node b = new Node(4);
        Node c = new Node(7);
        Node d = new Node(7);

        a.next = b;
        b.next = c;
        c.next = d;

        System.out.println("Original List:");
        printList(a);
//insert at end
        System.out.println( deleteNode(a,4));

        printList(a);
    }
}
