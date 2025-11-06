import java.util.ArrayDeque;
import java.util.Queue;
import java.util.*;
/*


public class queue {
    public static void main(String[] args) {

        Queue<Integer> q= new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q);
       /* System.out.println(q.size()); //3
        q.remove();//[2,3]
        System.out.println(q);
        q.poll(); //[3]
        System.out.println(q);
        System.out.println(q.element()); //[3]
        System.out.println(q.peek()); //[3]
        */
        //Queue <Integer> helper=new ArrayDeque<>();
      //  while(q.size()>0){
            //System.out.println(q.peek());
          //  helper.add(q.poll());
        //}
        //while(helper.size()>0){
        //    q.add(helper.poll());
      //  }
    //}
                //}
//displaying queue in the form of array
/*
public class queue {
    public static class queueA{
       int f=-1;
       int r=-1;
       int size=0;
       int[]arr=new int[5];
       public void add(int val){
           if(r==arr.length-1){
               System.out.println("queue is full");
               return;
           }
           if(f==-1){
               f=r=0;
               arr[0]=val;
           }
           else{

               r++;

           }
           arr[r]=val;
           size++;
       }
       public int remove(){
           if(size==0) {
               System.out.println("queue is empty");
               return -1;
           }
           int removed=arr[f];
           f++;
           size--;
           return removed;
       }
       public int peek(){
           if(size==0) {
               System.out.println("queue is empty");
               return -1;
           }
           return arr[f];
       }
       public void display(){
           if(size==0){
               System.out.println("quese is empty");
           }
           else{
               for(int i=f;i<=r;i++){
                   System.out.print(arr[i]+" ");
               }
           }
           System.out.println();
       }
    }
    public static void main(String[] args) {
        queueA q=new queueA();
       // q.display();
//Queue <Integer> q=new LinkedList<>();
q.add(2);
        q.add(2);
        q.add(9);
        q.add(5);
        q.add(6);
        q.display();
        //q.add(7);
        //q.add(9);
        System.out.println( q.remove());//2
q.display();//2956
        System.out.println( q.peek());//2
 }
}
 */

//implementing by using linklist
/*
public class queue {
    public static class Node{
        int val;
        Node next;
Node(int val){
    this.val=val;
}
    }
    public static class queuell{
        Node head=null;
        Node tail=null;
        int size=0;
        public void add(int x){
            Node temp=new Node(x);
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
                System.out.println("queue is empty");
                return -1;
            }
            return head.val;
        }
        public int remove(){
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }


                int x = head.val;
                head = head.next;
                return x;

              //  size--;

        }
        public void display(){
            if(size==0){
                System.out.println("queue is empty");
                return ;
            }
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        }


    public static void main(String[] args) {
queuell q=new queuell();
q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.display();
        System.out.println( q.peek());//2
        q.remove();
        q.display();
        System.out.println( q.peek()); //3
    }
}
 */
//circular queuuue by using array
/*
public class queue {
    public static class cqa{
        int f=-1;
        int r=-1;
        int size=0;
        int[] arr=new int[100];
        public void add(int val) throws Exception{
            if(size==arr.length){
                throw new Exception("queue is full");
            }
            else if(size==0){
                f=r=0;
                arr[0]=val;
               size++;

            }else if(r<arr.length-1){//normal case
                arr[++r]=val;
            }
            else if(r==arr.length-1){
                r=0;
                arr[0]=val;
            }
            size++;
        }
        public int remove() throws Exception{
            if(size==0){
                throw new Exception("queue is full");
            }
            else {
                int val=arr[f];
                if(f== arr.length) f=0;
                else f++;
                size--;
                return val;
            }


        }
        public int peek() throws Exception{
            if(size==0){
                throw new Exception("queue is full");
            }
            else return arr[f];
        }
        public void display(){
            if(size==0){
                System.out.println("queue is empty");
            }
            else if(f<=r){
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            else{
                for(int i=f;i< arr.length;i++){
                    System.out.print(arr[i]+" ");
                }
                for(int i=0;i< r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) throws Exception{
cqa q=new cqa();
q.display();
q.add(1);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.display();
        System.out.println(q.peek());
        q.remove();
                q.display();
    }
}
 */
// implement deque
/*
public class queue {
    public static void main(String[] args) {
        Deque <Integer> q=new LinkedList<>();
        q.addFirst(2);
        q.addLast(3);
        System.out.println(q);
        q.removeFirst();
        q.removeLast();
        System.out.println(q.getFirst());//peek
        System.out.println(q.getLast());
    }
}
 */
//reverse queue
/*
public class queue {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(2);
        q.add(3);
         q.add(4);
        q.add(5);
        q.add(6);
        Stack<Integer> st=new Stack<>();
        while(q.size()>0) {
st.push(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
        System.out.println(q);
    }
}
 */
//implementing stack using queues

