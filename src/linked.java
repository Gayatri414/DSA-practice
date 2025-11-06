/*
public  class linked {
    public static class node{
        public static void displayr(node head){ // by using recursion method
            if(head==null) return;
            System.out.println(head.data);
            displayr(head.next);
        }


     public   static void display( node head){
            node temp=head;
            while(temp!=null){
                System.out.println(  temp.data +" ");
                temp=temp.next;
            }
            return ;
        }
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }


    public static void main(String[] args) {
node a=new node(2);
node b=new node(3);
node c=new node(4);
node d=new node(7);
node e=new node(9);
        System.out.println(a.next); // value will come null
a.next=b;//address of b lik a to b
b.next=c;
c.next=d;
d.next=e;
      /*  System.out.println(a.next);//value come linked$node@6acbcfc0
        System.out.println(a.data);//2
        System.out.println(a.next.data);//3
        System.out.println(a.next.next.data); // c ki value will come //4
        System.out.println(c.data);//4
      System.out.println(b.next.data); //4
    System.out.println(b.data);//3

       */
        /*
        node temp=a;
        for(int i=1;i<=5;i++){ // this is loop is used when size is known
            System.out.println(temp.data+ " ");
           temp=temp.next;

        }
         */
        // while lopp is used
       /*
       node temp=a;
       while(temp!=null){ // this loop is used when size is not defined
            System.out.println(a.data +" ");
            temp=temp.next;
        }
  */
//node.display(a);
//node.displayr(a);

//    }

//}
//*/
//implement a method to find out the length of a linked list(iterative or recursive)

/*
public class linked {

    public static class node {
        public static int length(node a) {
            int count = 0;
            while (a != null) {
                count++;
                a = a.next;

            }
            return count;
        }


        int data;
        node next;

        node(int data) {
            this.data = data;
        }
    }

        public static void main(String[] args) {
            node a = new node(2);
            node b = new node(5);
            node c = new node(6);
            node d = new node(9);
            a.next = b;
            b.next = c;
            c.next = d;
            System.out.println( node.length(a));
        }
   }

 */
//implement a method to insert a node at the end(tail) of linked list
/*
public class linked {
    public static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }
    public static class linklist{
        node head=null;
        node tail=null;
        void insertAtEnd(int val){
            node temp=new node(val);
            if(head==null){
                head=temp;

            }
            else{
                tail.next=temp;

            }
            tail=temp;


        }
        public static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
linklist ll=new linklist();
ll.insertAtEnd(4);
ll.insertAtEnd(6);
ll.insertAtEnd(8);
      ll.display();
    }
}
 */
//implement a method to insert a node at the start of linked list
/*
public class linked {
    public static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }
    public static class linklist{
        node head=null;
        node tail=null;
        void insertAtbeginning(int val){
            node temp=new node(val);
            if(head==null){//empty list
                head=temp;
                tail=temp;

            }
            else{ //non empty list
                temp.next=head;
                head=temp;

            }
            tail=temp;


        }
        void display( ){
            node temp= head;
            while(temp!=null){
                System.out.println(  temp.data +" ");
                temp=temp.next;
            }
            return ;
        }

        }
    public static void main(String[] args) {
        linklist ll=new linklist();
        ll.insertAtbeginning(4);
        ll.insertAtbeginning(6);
        ll.insertAtbeginning(8);
        ll.display();
    }

}
 */
//implement a method to insert at any given  index
/*
public class linked {


    // Node class
    public static class Node {
        int data;       // should be int, not Node
        Node next;
      //  Node head=null;

        Node(int data) {  // constructor with int value
            this.data = data;
        }
    }


    // Linked List class
    public static class LinkedList {
        Node head = null;
        Node tail=null;

        // Insert at any given index
        void insertAt(int idx, int val) {
            Node newNode = new Node(val);

            if (idx == 0) {
                // insert at beginning
                newNode.next = head;
                head = newNode;
                return;
            }

            Node temp = head;
            for (int i = 0; i < idx - 1; i++) {
                if (temp == null) {
                    System.out.println("Index out of bounds.");
                    return;
                }
                temp = temp.next;
            }

            if (temp == null) {
                System.out.println("Index out of bounds.");
                return;
            }

            newNode.next = temp.next;
            temp.next = newNode;
        }

        // Display the linked list
        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        //implement a method to return the element at any given index of the linked list
        int getAt(int idx){

            Node temp=head;
            for(int i=1;i<=idx;i++){
                temp=temp.next;
            }
            return temp.data;
        }
        //implement a function to delete a node at a given index
        void  deleteAt(int idx){
            if(idx==0){
                head=head.next;
            }
            Node temp=head;
            for(int i=1;i<=idx-1;i++){
               temp=temp.next;
               tail=temp;

                //temp.next=temp.next.next;
            }
            temp.next=temp.next.next;
display();
        }

    }

    // Main method to test
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertAt(0, 10); // 10
        list.insertAt(1, 20); // 10 -> 20
        list.insertAt(1, 15); // 10 -> 15 -> 20
        list.insertAt(3, 25); // 10 -> 15 -> 20 -> 25
        list.insertAt(5, 30); // invalid index

        list.display();// Output: 10 15 20 25
        System.out.println(list.getAt(3));
         list.deleteAt(0);

    }


}

 */
//interview question
//finding nth node from the end of linked list
/*
public class linked {
    public static Node nthNode(Node head,int n){//where n is index
        int size=0;
        Node temp=head;
        while(temp!=null){
            size++;
           temp=temp.next;
        }
int m=size-n+1;
        temp=head;
        //mth node from start
        for(int i=1;i<=m-1;i++){
            temp=temp.next;
        }
        return temp;
    }
    public static Node nthNode2(Node head,int n){// traverse in one loop
        Node slow=head;
        Node fast=head;
        for(int i=1;i<=n;i++){
            fast=fast.next;
        }
        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }
        return slow;
    }
   public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }

    }
    public static Node deleteNthFromEnd(Node head,int n){//removing node from end of linkedlist
        Node slow=head;
        Node fast=head;
        for(int i=1;i<=n;i++){
            fast=fast.next;
        }
        if(fast==null){
            head=head.next;
            return head;

        }
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        display(head);
        return head;
    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {

        Node a=new Node(100);
        Node b=new Node(55);
        Node c=new Node(70);
        Node e=new Node(89);
        Node f=new Node(90);
        Node g=new Node(50);
        Node h=new Node(30);
        a.next= b;
        b.next=c;
        c.next=e;
        e.next=f;
        f.next=g;
        g.next=h;
        Node q =nthNode(a,2);
        System.out.println(q.data);
        Node s=nthNode2(a,2);
        System.out.println(s.data);
       a= deleteNthFromEnd(a,7);
        display(a);
    }
}
 */
//finding intetrsection of two linked list
//hint 1=find the length of both list
//hint 2=increment the bigger list by m-n step
//leetcode
/*

public class linked {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }
    public Node getIntersectNode(Node headA,Node headB){
        Node tempA=headA;
        Node tempB=headB;
        int lengthA=0;
        while(tempA!=null){
            lengthA++;
            tempA=tempA.next;
        }
        int lengthB=0;
        while(tempB!=null){
            lengthB++;
            tempB=tempB.next;
        }
        tempA=headA;
        tempB=headB;
        if(lengthA>lengthB){
            int step=lengthA-lengthB;
            for(int i=1;i<=step;i++){
                tempA=tempA.next;
            }
        }else {
            int step=lengthB-lengthB;
            for(int i=1;i<=step;i++){
                tempB=tempB.next;
            }
        }
        while(tempA!=tempB){
            tempA=tempA.next;
            tempB=tempB.next;
        }
        return tempA;
    }
    public static void main(String[] args) {

        Node a=new Node(100);
        Node b=new Node(55);
        Node c=new Node(70);
        Node e=new Node(89);
        Node f=new Node(90);
        Node g=new Node(50);
        Node h=new Node(30);
        a.next= b;
        b.next=c;
        c.next=e;
        e.next=f;
        f.next=g;
        g.next=h;

    }
}
 */
//finding middle elements of a linked list
// slow and fast -hint 1
//fast=2x hint 2
// reverse linklist
public class linked{
    public static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }
    public static Node reverse(Node head){
        if(head.next==null) return head;
        Node newHead=reverse(head.next);
        head.next.next=head; //interchanging the nodes
        head.next=null;
        return newHead;
    }
     public static void display(Node head){
         if(head==null) return ;
         System.out.println(head.val+" ");
         display(head.next);
         //System.out.println(head.val+" ");
    }
    public static void main(String[] args) {
        Node a=new Node(3);
        Node b=new Node(4);
        Node c=new Node(5);
        Node d=new Node(6);
        Node e=new Node(7);
        Node f=new Node(8);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        f.next=null;
       display(a);
        System.out.println();
       a=reverse(a);
       display(a);
    }
}
//reverse time commplexity o(1)
// agla=curr.nxt
//curr.nxt=null;
//prev=curr;
//curr=agla
//leetcode



