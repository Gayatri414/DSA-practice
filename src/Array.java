import java.util.*;
//taking array as a input
/*
public class Array {
    public static void main(String[] args) {
int[]arr=new int[5];
//arr[0]=5;
//arr[1]=6;
//arr[2]=7;
//arr[3]=8;
//arr[4]=9;
        System.out.println("enter array elements:");
for(int i=0;i< arr.length;i++){
    Scanner sc=new Scanner(System.in);
    arr[i]=sc.nextInt();
   // System.out.println(arr[i]);
}
    }
}
 */
//array reference in java--Shallow copy because new memory is not form
/*
public class Array {
    static void printArray(int []arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[]arr=new int[5];
arr[0]=5;
arr[1]=6;
arr[2]=7;
arr[3]=8;
arr[4]=9;

        printArray(arr);

//trying to copy arr to arr_2
int[] arr_2=arr;

printArray(arr_2);
//changing arr_2 some values
        arr_2[0]=0;
        arr_2[1]=0;
        printArray(arr);//00789
        printArray(arr_2);//00789

    }
}
 */
//clone array--deep copy new memory is allocated
/*
public class Array {
    static void printArray(int []arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[]arr=new int[5];
        arr[0]=5;
        arr[1]=6;
        arr[2]=7;
        arr[3]=8;
        arr[4]=9;

        printArray(arr);

//trying to copy arr to arr_2
        //int[] arr_2=arr.clone(); //both do the same work
        int[] arr_2=Arrays.copyOf(arr,arr.length);
        //int [] arr_2=Arrays.copyOfRange(arr,0,arr.length);

     //   printArray(arr_2);
//changing arr_2 some values
        arr_2[0]=0;
        arr_2[1]=0;
        printArray(arr);//00789
        printArray(arr_2);//00789

    }
}
 */
//count the number of occurance of aparticular element x
/*
public class Array{
    static void printArray(int []arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static int OCC(){
        int count=0;
        int x=5;
       int[] arr={1,3,4,6,5,5};
       printArray(arr);
       for(int i=0;i< arr.length;i++){
           if(arr[i]==x){
               count++;
               System.out.println(count);
           }
       }
       return count;

    }
    public static void main(String[] args) {
        OCC();
    }
}
 */
//find the last occurance of an element x in a given array
/*
public class Array {
    static void printArray(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static int  LastOcc(){
        int[]arr={1,3,3,3,4,6,7,3};
        int x=3;
        int LastIndex=-1;
        printArray(arr);
        for(int i=0;i< arr.length;i++){
            if(arr[i]==x){
                LastIndex=i;

                //System.out.println(LastIndex);
               // return LastIndex;
            }
        }
       return LastIndex;
    }
    public static void main(String[] args) {
int a=LastOcc();
        System.out.println(a);
    }
}
 */

// check if the array is sorted or not
/*
public class Array {
    static void printArray(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static boolean sorted() {
        int[] arr = {1, 2, 3, 4, 5, 6};
        boolean flag = true;
        printArray(arr);
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                flag=false;
                break;
            }
        }
        return flag;
    }


    public static void main(String[] args) {
boolean a=sorted();
        System.out.println(a);

    }
}

 */

//find the total number of pairs in the Array whose sum is equal to the given value x
/*
public class Array{
    static void printArray(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static int twoApproach(){
        int []arr={1,2,3,4,5,6,7};
        int target=7;
        int n= arr.length;
        int ans=0;

        for(int i=0;i<n;i++) {
            for(int j=i+1;j<n;j++) {

                    if (arr[i]+arr[j] == target) {
                        ans++;
                    }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
int a=twoApproach();
        System.out.println(a);
    }
}
 */
//count the number of triplet whose sum is equal to the given value x
/*
public class Array{
    static void printArray(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static int twoApproach(){
        int []arr={1,2,3,4,5,6,7};
        int target=7;
        int n= arr.length;
        int ans=0;

        for(int i=0;i<n;i++) {
            for(int j=i+1;j<n;j++) {
                for (int k = j + 1; k < n; k++) {

                    if (arr[i] + arr[j] +arr[k]== target) {
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int a=twoApproach();
        System.out.println(a);
    }
}
 */
//Array manipulation
//find the unique number in a given Array where all the elements are being repeated twice witgg one value beingn unique
/*
public class Array {
    static void printArray(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static int findUnique(){
        int []arr={1,2,2,3,4,4,1};
        printArray(arr);
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                     arr[i]=-1;
                     arr[j]=-1;
                }
            }
        }
        int ans=-1;
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                ans=arr[i];
            }
        }
        return ans;

    }
    public static void main(String[] args) {
        int a=findUnique();
        System.out.println(a);
    }
}
 */
//find the second largest element in the given array
/*
public class Array {
    static void printArray(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static int findMax(int[]arr){


        int mx=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mx){
mx=Integer.MIN_VALUE;
            }
        }
        int secondMax=findMax(arr);

        return secondMax;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enterr the size");
        int x=sc.nextInt();
        int []arr=new int[x];
        System.out.println("elements");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        printArray(arr);

    }
}
 */

//reverse of two numbers by using two approach method --inplace
/*
public class Array {
    static void printArray(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static int reverse(){
        int[]arr={1,2,3,4,5,6};
        int n=arr.length;
        printArray(arr);
        int left=0;
        int right=n-1;
    //    for(int i=0;i<n;i++){
            while(left!=right){
                int temp=left;
                left=right;
                right=left;
                left++;
                right--;

        }
        return -1;
    }
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println( reverse());

    }

 */
//rotate the given arrya'a' by k steps where k is non negative note:k can be greater than n as well
//two loops-- n-k to n second loop--0 to n-k
/*
static int[]rotate(int[]arr,int k){
    int n=arr.length;
    k=k%n;
    int[]ans=new  int[n];
int j=0;
for(int i=n-k;i<n;i++){
    ans[j++]=arr[i];

}
for(int i=0;i<n-1;i++){
    ans[j++]=arr[i];
}
return ans;
}
 */
//sort an array 0 and 1
/*
static void sortZerosAndOnes(){
int n=arr.length;
int zroess=0;
//count number of zeroes
for (int i=0;i<n;i++){
zeres++;
}
//0 to zeroes-1; zeroes to n-1:1
for(int i=0;i<n;i++){
if(i<zeroes){
arr[i]=0;
}else{
arr[i]=1;
}

}
}
 */
//by using two pinter approach
/*
public class Array {
    static void zero(int[]arr){
        int left=0;
        int n= arr.length;
        int right=n-1;
        while(left<right){
            if(arr[left]==1&&arr[right]==0){
                int temp=left;
                left=right;
                right=temp;
                left++;
                right--;
            }  if (arr[left]==0) {
                left++;

            }if(arr[right]==1){
                right--;
            }
        }
    }

    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
        System.out.println("length");
int x=sc.nextInt();
        System.out.println("enter the no of elements");
        int []arr=new int[x];
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
            System.out.print(arr[i]+" ");
        }
        System.out.println("sorted array");
        zero(arr);
    }
}
 */
//given an array of integers 'a',move all the even integers at the beginning of the array
//followed by all the odd integers does not matter.return any array that satisfies the condition
/*
public class Array {
    static void printArray(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    static void swap(int[]arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    static void sortArrayByparity(int[]arr){
        int n=arr.length;
        int left=0;
        int right=n-1;
        while(left<right){
            if(arr[left]%2==1&&arr[right]%2==0){
                swap(arr,left,right);
                left++;
                right--;
            }
            if(arr[left]%2==0){
                left++;
            }
            if(arr[right]%2==1){
                right--;
            }
        }
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
        System.out.println("length");
        int[]arr=new int[n];
        for(int i=0;i<=n;i++){
            arr[i]=sc.nextInt();
            System.out.println(arr[i]+" ");
        }
        printArray(arr);
        sortArrayByparity(arr);
        printArray(arr);
    }
}
 */
// given an integer array 'a' sorted in non-decreasimg order, return an array
//of the square of each number sorted in non decreasing order
/*
static void sortsquare(){
    int n=arr.length;
    int left=0;int right=n-1;
    int[]ans=new int[];
    while(left<=right){
        if(Math.abs(arr[left]>abs.arr[right])){
            ans[k++]=arr[left]*arr[right];
            left++;
        }else{
            ans[k++]=arr[right];
            right--;
        }
    }
    reverse(ans);
    printArray(ans)
}
 */
//2D ARRAY
//write a program to store 10 at every index of a 2D matrix with 5 rows and 5 coloumns
/*
public class Array {
   static void index(int arr[][]){
       for(int i=0;i<5;i++){
           for(int j=0;j<5;j++){
               arr[i][j]=10;
               System.out.print(arr[i][j]+" ");
           }
           System.out.println();
       }
   }


    public static void main(String[] args) {
       int[][]arr=new int[5][5];

       index(arr);
    }
}
 */
//write two program to add two matrices and save the reult in one of the given matrices
/*
public class Array {
    public static void sum(int[][]arr1,int[][]arr2,int r1,int c1,int r2,int c2){
        if(r1!=r2||c1!=c2) {
            System.out.println("it is not valid");
        }

        int [][]ans=new int[r1][c1];

        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                ans[i][j]=arr1[i][j]+arr2[i][j];
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("r1");
        int r1=sc.nextInt();
        System.out.println("c1");
        int c1=sc.nextInt();
        System.out.println("r2");
        int r2=sc.nextInt();
        System.out.println("c2");
        int c2=sc.nextInt();
        int [][]arr1=new int[r1][c1];
        int [][]arr2=new int[r2][c2];
        System.out.println("arr1");
        for(int i=0;i<r1;i++){
            for( int j=0;j<c1;j++){
                arr1[i][j]=sc.nextInt();

                System.out.print(arr1[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("arr2");
        for(int i=0;i<r2;i++){
            for( int j=0;j<c2;j++){
                arr2[i][j]=sc.nextInt();
               // System.out.print(arr2[i][j]+" ");
            }
            System.out.println();
        }
       sum(arr1,arr2,r1,c1,r2,c2);

    }
}
 */
// give the matrix 'a' of dimention n*m and two coordinates (l1,r1)and(l2,r2).return the sum of the rectangle from (l1,r1)to(l2,r2)
/*
public class Array {
//    public static void prefix(int[][]arr){
//        int r=4;
//        int c=4;
//        for(int i=0;i<r;i++){
//            for(int j=1;j<c;j++){
//                arr[i][j]+=arr[i][j-1];
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }

  public  static void  range(int[][]arr,int l1,int r1,int l2,int r2){
for(int i=l1;i<l2;i++){
    for(int j=r1;j<r2;j++){
        arr[i][j]+=arr[i][j];
        System.out.print(arr[i][j]+" ");
    }
}


  }
    public static void main(String[] args) {
        int[][]arr=new int[4][4];
        Scanner sc=new Scanner(System.in);
        System.out.println("arr");
        for(int i=0;i<4;i++){
            for( int j=0;j<4;j++){
                arr[i][j]=sc.nextInt();

                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        //prefix(arr);
        range(arr,1,1,2,2);
    }
}
     */
// find largest element of a given 2d array of integers
/*
public class Array {
    public static void largest(int [][]arr,int r,int c){
        int ans=Integer.MIN_VALUE;

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++) {
                if (arr[i][j] > ans) {
                    ans=arr[i][j];
                }
            }
            }
            System.out.println("Max:"+ans);
        }

    public static void main(String[] args) {
        int[][]arr=new int[2][2];
        Scanner sc=new Scanner(System.in);
        System.out.println("arr");
        for(int i=0;i<2;i++){
            for( int j=0;j<2;j++){
                arr[i][j]=sc.nextInt();

                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        largest(arr,2,2);
    }
}
 */
// write a program to print the row number having the maximum sum in a given matrix
/*
public class Array {

    public static void sum(int[][] arr,int r,int c){

        for(int i=0;i< arr.length;i++){
            int sum1=0;
            for(int j=0;j<arr[0].length;j++){
//                if(i==0 && j<=c){
//                    sum1+=arr[i][j];
//                    System.out.println(sum1);
//                }if(i==1)

               sum1= sum1+arr[i][j];
                System.out.println(sum1);

            }
        }


    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("r");
        int r= sc.nextInt();
        System.out.println("c");
        int c=sc.nextInt();
        int[][]arr=new int[r][c];
        System.out.println("arr");
        for(int i=0;i<r;i++){
            for( int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();

                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sum(arr,r,c);
    }
}
 */
//write a function which accepts a 2d array of integers and its size as arguments and display the elementn of middle row and the element of middle column
public class Array {
    public static void middle(int arr[][],int r,int c) {
        int m = r / 2;
        int n = c / 2;
        for (int i = 0; i < r; i++) {
            System.out.print(arr[i][m] + " ");
        }
        System.out.println();
            for (int j = 0; j < c; j++) {
                System.out.print(arr[n][j]+" ");

            }

        }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("r");
        int r= sc.nextInt();
        System.out.println("c");
        int c=sc.nextInt();
        int[][]arr=new int[r][c];
        System.out.println("arr");
        for(int i=0;i<r;i++){
            for( int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();

                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        middle(arr,r,c);
    }
}