import  java.util.*;
/*public class stack {
    public static void main(String[] args) {
        Stack <Integer> st=new Stack<>();
        st.push(23);
        st.push(45);
        st.push(56);
        st.push(78);
        st.push(90);
        st.push(89);
        st.push(34);
        st.push(44);
      //  System.out.println(st.peek()); //return first element
        System.out.println(st);
      //  System.out.println(st.size());
        /*
        while(st.size()>0){
            System.out.println( st.pop());
        }

         */
       // System.out.println();
        //reverse the stack
        /*Stack<Integer> rt=new Stack<>();
        while(st.size()>0){
            rt.push(st.pop());
            System.out.println(rt);
        }

         */
  //  }
//}
// insert at bottom/insert at any index
/*
public class stack {

    public static void main(String[] args) {
        Stack <Integer> st=new Stack<>();
        st.push(23);
        st.push(45);
        st.push(56);
        st.push(78);
        st.push(90);
        st.push(89);
        st.push(34);
        st.push(44);
        System.out.println(st);
        int idx=2;
        int x=2;
        Stack <Integer> temp= new Stack<>();
        while(st.size()>idx){
            temp.push(st.pop());

        }
        st.push(2);
      while(temp.size()>0) {
            st.push(temp.pop());
        }
        System.out.println(st);


    }
}
 */
/*
public class stack{
    public static void recursively(Stack <Integer> st){ //display reverse by using recursion
        if(st.size()==0) return;
int top=st.pop();
        System.out.println(top+" ");
        recursively(st);
        st.push(top);
    }
    public static void main(String[] args) {
        Stack <Integer> st=new Stack<>();
        st.push(23);
        st.push(45);
        st.push(56);
        st.push(78);
        st.push(90);
        st.push(89);
        st.push(34);
        st.push(44);
        /*
        int n =st.size();
        int[]arr=new int[n];
        for(int i=n-1;i>=0;i--){
            arr[i]=st.pop();
        }
        for(int i=0;i<n;i++){
            System.out.println( st.push(arr[i]));

        }


        System.out.println();
        recursively(st);
    }
}
*/
// check whether a given bracket sequence is balanced or not
//rules 1. opening=push
//2 closing a.st top =open bracket=pop  b. if st is empty return false
/*
public class stack {
    public static boolean isBalanced(String str){
        Stack<Character> st=new Stack<>();
        int n= str.length();
        for(int i=0;i<n;i++){
            char ch=str.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{'){
                st.push(ch);
            }else{
                if(st.size()==0) {
                    return false;
                }
                if(st.peek()=='('||st.peek()=='{'||st.peek()=='[') st.pop();
                }
            }
        if(st.size()>0) return false;
       else  return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(isBalanced(str));
    }
}
 */
//given a subsequence of numbers remove all the consecutive subsequence of length greater than or equal to 2 that contain the same element

/*public class stack{
    public static int[]remove(int[] arr) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            if (st.size() == 0||st.peek()!=arr[i]) st.push(arr[i]);
          //  if (st.peek() != arr[i]) st.push(arr[i]);
        else if(arr[i]==st.peek()) {
                if (i== arr.length-1||arr[i] != arr[i + 1])
                    st.pop();
            }

        }
        int[]res=new int[st.size()];
        int m=res.length;
        for (int i=m-1;i>=0;i--){
            res[i]=st.pop();
        }
        return res;
    }
    public static void main(String[] args) {
        int[] arr={1,2,2,3,10,10,4,4,4,5,7,7,2};
        int[] res=remove(arr);
        for(int i=0;i<res.length;i++){
            System.out.print(res[i]+" ");
        }
    }
}
 */
//next greater no using array
/*
public class stack {
    public static void main(String[] args) {
        int []arr={1,3,2,1,8,6,3,4};
        int[] res=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            res [i]=-1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>arr[i]){
                    res[i]=arr[j];
                    break;
                }
            }
        }
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int i=0;i< res.length;i++){
            System.out.print(res[i]+ " ");
        }
    }
}
*/
//next greater number by using stack
/*
public class stack {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 1, 8, 6, 3, 4};
        int[] res = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        res[n-1]=-1;
        st.push(arr[n-1]);
        for (int i = n - 2; i >0; i--) {
            while (st.peek() < arr[i] && st.size() > 0) {
                st.pop();
                if (st.size() == 0) res[i] = -1;
                else res[i] = st.peek();
                st.push(arr[i]);
            }
        }

        //  int[]res=new int[st.size()];
        int m = res.length;
        for (int i = m - 1; i >= 0; i--) {
            res[i] = st.pop();
        }
        // return res;

    }
}
 */
// INFIX
/*
public class stack{
    public static void main(String[] args) {
        String str="9-(5+3)*4/6";
        Stack <Integer>val=new Stack<>();
        Stack <Character> op=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            int ascii=(int)ch;
            if(ascii>48&&ascii<57) val.push(ascii-48);
            else if(op.size()==0|| ch=='('||op.peek()=='(') op.push(ch);
            else if(ch==')'){
                while(op.peek()!='('){
                    int v2=val.pop();
                    int v1=val.pop();
                    if(op.peek()=='-')  val.push(v1-v2);
                    if(op.peek()=='+')  val.push(v1+v2);
                    if(op.peek()=='*')  val.push(v1*v2);
                    if(op.peek()=='/')  val.push(v1/v2);
                    op.pop();
                }
op.pop();
            }
            else{
                if(ch=='+' ||ch=='-'){
                    int v2=val.pop();
                    int v1=val.pop();
                    if(op.peek()=='-')  val.push(v1-v2);
                    if(op.peek()=='+')  val.push(v1+v2);
                    if(op.peek()=='*')  val.push(v1*v2);
                    if(op.peek()=='/')  val.push(v1/v2);
                    op.pop();
                    op.push(ch);

                }
                if(ch=='*' ||ch=='/'){
                    if(op.peek()=='*'||op.peek()=='/'){
                        int v2=val.pop();
                        int v1=val.pop();
                        if(op.peek()=='-')  val.push(v1-v2);
                        if(op.peek()=='+')  val.push(v1+v2);
                        if(op.peek()=='*')  val.push(v1*v2);
                        if(op.peek()=='/')  val.push(v1/v2);
                        op.pop();
                        op.push(ch);
                    } else{
                        op.push(ch);
                    }
                }
            }
        }
        while(val.size()>1){
            int v2=val.pop();
            int v1=val.pop();if(op.peek()=='-')  val.push(v1-v2);
            if(op.peek()=='+')  val.push(v1+v2);
            if(op.peek()=='*')  val.push(v1*v2);
            if(op.peek()=='/')  val.push(v1/v2);
            op.pop();
        }
        System.out.println(val.peek());
    }
}

 */
//INFIX TO PREFIX EXPRESSION A+B==+AB
/*
public class stack {
    public static void main(String[] args) {
        String str="9-(5+3)*4/6";
        Stack <String>val=new Stack<>();
        Stack <Character> op=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            int ascii=(int)ch;
            if(ascii>48&&ascii<57) {
                String s=" "+ch;
            }
            else if(op.size()==0|| ch=='('||op.peek()=='(') op.push(ch);
            else if(ch==')'){
                while(op.peek()!='('){
                    int v2=val.pop();
                    int v1=val.pop();
                    if(op.peek()=='-')  val.push(v1-v2);
                    if(op.peek()=='+')  val.push(v1+v2);
                    if(op.peek()=='*')  val.push(v1*v2);
                    if(op.peek()=='/')  val.push(v1/v2);
                    op.pop();
                }
                op.pop();
            }
            else{
                if(ch=='+' ||ch=='-'){
                    int v2=val.pop();
                    int v1=val.pop();
                    if(op.peek()=='-')  val.push(v1-v2);
                    if(op.peek()=='+')  val.push(v1+v2);
                    if(op.peek()=='*')  val.push(v1*v2);
                    if(op.peek()=='/')  val.push(v1/v2);
                    op.pop();
                    op.push(ch);

                }
                if(ch=='*' ||ch=='/'){
                    if(op.peek()=='*'||op.peek()=='/'){
                        int v2=val.pop();
                        int v1=val.pop();
                        if(op.peek()=='-')  val.push(v1-v2);
                        if(op.peek()=='+')  val.push(v1+v2);
                        if(op.peek()=='*')  val.push(v1*v2);
                        if(op.peek()=='/')  val.push(v1/v2);
                        op.pop();
                        op.push(ch);
                    } else{
                        op.push(ch);
                    }
                }
            }
        }
        while(val.size()>1){
            int v2=val.pop();
            int v1=val.pop();if(op.peek()=='-')  val.push(v1-v2);
            if(op.peek()=='+')  val.push(v1+v2);
            if(op.peek()=='*')  val.push(v1*v2);
            if(op.peek()=='/')  val.push(v1/v2);
            op.pop();
        }
        System.out.println(val.peek());
    }
}

 */

