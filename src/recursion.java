import java.sql.SQLOutput;
import java.util.*;
import java.util.Scanner;

/* identify the smaller problem-let recurssion solve it-self work-base case*/

//1 increasing order of numbers
/*
public class recursion {
    static int  print( int n){
        if(n==1){
            System.out.println("1");
            return 1;
        }
        print(n-1);
        System.out.println(n);
        return n;
    }
    public static void main(String args[]){
Scanner sc= new Scanner(System.in);
int n=sc.nextInt();
print(n );
    }
}
 */

// 2   program to print all natural numbers fron n to 1
/*
public class recursion{
    static int print(int n){
        if(n==1){
            System.out.println("1");
            return 1;
        }
        System.out.println(n);
        print(n-1);
        return n;
    }
    public static void main(String args[]){
Scanner sc= new Scanner(System.in);
int n=sc.nextInt();
        System.out.println("value of n "+n);
        print(n);
    }
}
 */
//program to find 5!
/*
public class recursion{
    static int  fibo(int n){
        if(n==0){
            System.out.println("1");
            return 1;
        }
       // int m=n*n-1;
        return n*fibo(n-1);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(n*fibo(n-1));


    }
}
 */
//fibonacci series
/*
public class recursion {
    static int fibo(int n) {
        if (n == 0 || n == 1) {
            return n;
        }

        int a = fibo(n - 1);
        int b = fibo(n - 2);
        return a + b;

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //System.out.println(n+fibo(n-1));
        for (int i = 0; i <= n; i++) {
            System.out.println(fibo(i));
        }
    }
}
*///given an integer find out sum of its digit using recurssion for eg 513
/*
 public class recursion {
    static int sum(int n){
        if(n>=0 && n<=9)
            return n;

        return sum(n/10)+sum(n%10);

    }
    public static void main(String args[]){
//        Scanner sc =new Scanner(System.in);
//        int n=sc.nextInt();
//        sum(n);
        System.out.println(sum(456));
    }
}
 */
//count of digits
/*
public class recursion {
    static int count(int n){
        if(n==0)
            return 0;
      return 1+ count(n/10);
    }
    public static void main(String args[]){
        System.out.println(count(678));
    }
}
 */
//when two numbers p &q find the value p^q
/*
public class recursion {
    static int num(int p,int q){
        if(q==0) return 1;
        return p*num(p,q-1);

    }
    public static void main(String args[]){
        System.out.println(num(5,2));
    }
}
 */
// given a number num and a value k print k multiples of num
/*
public class recursion{
    static int  mul(int n,int k){
        if(k==0) return 0;
        mul(n,k-1);
        System.out.println(n*k);
        return n ;
    }
    public static void main(String args[]){
        System.out.println(mul(3,8));
    }
 */
//given a number n find the sum  1-2+3-4+5-6
/*
public class recursion {
    static int sum(int n){
        if(n==0) return 0;
        if (n%2==0) {
            return sum(n - 1) + n;
        }
        else {
            return sum(n - 1) - n;
        }

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //System.out.println(sum());
        System.out.println(sum(n));
    }
}

 */
//gcd by using iterrative(long division)
/*
public class recursion{
    static  int igcd(int x,int y){
        while(x%y!=0){
            int rem=x%y;
            x=y;
            y=rem;
        }
        return y;
    }
    public static void main(String args[]) {
Scanner sc=new Scanner(System.in);
int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println( igcd(x,y));
    }
}
 */
//euclids algorithm for gcd ,gcd(x,y)=gcd(y,x%y) and gcd(x,0)=x
/*
public class recursion{
    static  int igcd(int x,int y){
        if(y==0){
            return x;
        }
        return igcd(y,x%y);
    }
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println( igcd(x,y));
    }
}
 */
//examples on array
/*
public class recursion{
    static void printArray(int []arr,int idx){
        if(idx==arr.length) return;
        System.out.println(arr[idx]);
        printArray(arr,idx+1);
    }
    public static void main(String args[]){
int [] arr={4,6,7,8,9};
printArray(arr,0);
    }
}
 */
//print the maximum value of the array
/*
public class recursion{
    static int max(int [] arr,int idx){
        if(idx== arr.length-1){
            return  arr[idx];
        }
         int a=max(arr,idx+1);
        System.out.println(Math.max(arr[idx],a));
        return Math.max(arr[idx],a);
    }
    public static void main(String args[]){
int [] arr={2,4,5,6,8,9};
        System.out.println(max(arr,0));

    }
}

 */
//find the sum  of elements in array
/*
public class recursion{
    static int sum(int [] arr,int idx){
        if(idx== arr.length-1){
            return arr[idx];
        }
        int a=sum(arr,idx+1);
        //System.out.println(a+arr[idx]);
        return a+arr[idx];
    }
    public static void main(String args[]){
        int [] arr={2,4,5,6,8,9};
        System.out.println(sum(arr,0));

    }
}
 */
// find the the target present in array
/*
public class recursion {
    static boolean search( int []a,int target,int idx){
        if(idx>=a.length){
            return false;
        }
        if(a[idx]==target){
            return true;
        }
        return(search(a, target,idx+1)) ;


    }
    public static void main(String[] args){
        int [] a={2,5,6,7,8};
        int target=6;
        if(search(a,target,0)){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
}

 */
//return all indices where target lie
/*
public class recursion {
    static  void find(int []arr,int n,int target,int idx){
        if(idx>=n){
            return;
        }
        if(arr[idx]==target){
            System.out.println(idx);
        }
        find(arr, n, target, idx+1);
    }
    public static void main(String[] args) {
        int[]arr={2,4,4,6,7};
        int target=4;
        int n=arr.length;
        find(arr,n,target,0);
    }
}
 */
//in the form arrayllist
/*
public class recursion {
    static ArrayList<Integer> find(int[]a,int n,int target,int idx){
if(idx>=n){
    return new ArrayList<>();//return empty arraylist
}
ArrayList<Integer > ans=new ArrayList<>();
if(a[idx]==target){
    ans.add(idx);
}

ArrayList<Integer> smallans=find(a,n,target,idx+1);
ans.addAll(smallans);
return ans;
    }
    public static void main(String[] args) {
        int[]a={1,3,5,6,8,8,9};
        int target=8;
        int n=a.length;
ArrayList<Integer> ans= find(a,n,target,0);
for(Integer i:ans){
    System.out.println(i);
}
    }
}
 */
// overview on Strimg
/*
public class recursion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(s);
        char ch= s.charAt(1);
        System.out.println(ch);
        for(int i=0;i<s.length();i++){
            System.out.println(s.charAt(i));
        }
        System.out.println(s.substring(2,4));
    }
}
 */
//remove all the occurance of 'a' from string
/*
public class recursion {
    static String remove(String s,int idx){
        if(idx==s.length()) return "";
        String smallans=remove(s,idx+1);
        char currChar=s.charAt(idx);
        if(currChar!='a'){
            return currChar +smallans;
        }
        else{
            return smallans;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println( remove(s,0));

    }
}
 */
//print the course to reverse code
/*
public class recursion{
    static String reverse(String s,int idx ,int n){
        if(idx==n){
            return "";
        }
        String cha =reverse(s,idx+1,n);
        String char1= String.valueOf(s.charAt(idx));
        return cha+char1;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int n=s.length();
        System.out.println(reverse(s,0,n));

    }
}
 */
// write a program to check is palindrome or not
/*
public class recursion{
    static boolean palindrome(String s,int l,int r){
        if(l>=r) return true;
        return(s.charAt(l)==s.charAt(r) && palindrome(s,l+1,r-1));

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        String s=sc.nextLine();
        System.out.println(palindrome(s,0,s.length()-1));

    }
}
*/
// given a string WAM to return all its subsequences in an arraylist .A String is a subsequences of a given String that is generated by deleting some character of a given string without changing its order
//input=abc
//output= a,b,c,ab,ac,abc
/*
public class recursion {
    static ArrayList<String> getSSQ(String s) {


        ArrayList<String> ans = new ArrayList<>();
if(s.length()==0){//base case
    ans.add("");
    return ans;
}
        char curr = s.charAt(0);
        ArrayList<String> smallAns=getSSQ(s.substring(1));//bc,b.c,""
   //ans=bc,b,c,"",abc,ab,ac,a
        for(String ss:smallAns){
       ans.add(ss);//bc
       ans.add(curr+ss);//abc
   }
        return ans;
    }
    public static void main(String[] args) {
ArrayList<String> ans=getSSQ("abc");
for(String ss:ans){
    System.out.println(ss);
}
    }
}

 */
//print the subsequences
/*
public   class recursion {
    static void printSSQ(String s,String currAns){
        if(s.length()==0) return;
        char curr=s.charAt(0);
        String remstring=s.substring(1);
        //curr char=choose to be part of currAns
        printSSQ(remstring,currAns+curr);
        //curr char=does not choose to be a part of currAns
        printSSQ(remstring,currAns);
        return;

    }
    public static void main(String[] args) {
        printSSQ("abc","");
    }
}
 */
//frojump
public class recursion {
static int best(int[] h,int n,int idx){
    if(idx==n-1) return 0;
    int op1=Math.abs(h[idx]-h[idx+1])+best(h,n,idx+1);
    if(idx==n-2) return 0;
    int op2=Math.abs(h[idx]-h[idx+2])+best(h,n,idx+2);
return Math.min(op1,op2);
}
    public static void main(String[] args) {
    int[ ] h={2,3,4,5};
    int n=h.length;
    System.out.println(best(h,n,0));
    }
}












