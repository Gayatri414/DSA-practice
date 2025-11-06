import java.util.Scanner;
//largest no
/*public class Main{
    public static void Largest(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no of elements ");
        int a=sc.nextInt();
        int[] max=new int[a];
        for(int i=0;i<max.length;i++) {
            System.out.println("enter elements " + (i + 1) + ":");
            max[i] = sc.nextInt();
        }
            int ans=max[0];
            for(int i=1;i<max.length;i++){
                if(max[i]>ans){
                    ans=max[i];
                }
            }
            System.out.println("largest no is "+ans);
        }

    public static void main(String[] args){
        Largest();
    }
    }

 */
//adding of two no by using multidimentional array
/*public class Main{

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("no of rows :");
        int r =sc.nextInt();
        System.out.println("no of coloums ");
        int c=sc.nextInt();
        int[][] arr1=new int[r][c];
        System.out.println("matrix 1");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){

                arr1[i][j]=sc.nextInt();

            }
        }
        int [][] arr2=new int[r][c];
        System.out.println("matrix 2");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
              //  System.out.print("matrix 2");
                arr2[i][j]=sc.nextInt();
            }
        }
        int [][] res=new int[r][c];
      //  System.out.println("result :");
        for(int i=0;i<r;i++){
           for(int j=0;j<c;j++){
              //  System.out.println("result :");
               res[i][j]=arr1[i][j]+arr2[i][j];
            }

        }
        System.out.println("result ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(res[i][j]+" ");
            }
            System.out.println();
        }

    }
}

 */


//recursion in java
//factorial
/*public class Main{
    public static int fact(int n){
        if(n==1||n==0)return 1;
        return n*fact(n-1);

    }
    public static void main(String []args){
        System.out.println(fact(4));
    }
}

 */
/*
public class Main{
    public static int fibo(int n){
        if(n<=1)return 1;
        return fibo(n-1)+fibo(n-2);
    }
    public static void main(String[] args){
        System.out.println(fibo(7));
    }
}

 */
//Strings
/*
public class Main {
    public static void main(String[] args) {
        String str = "hello";
        System.out.println(str);
         Scanner sc=new Scanner(System.in);
        String s= sc.nextLine();
        System.out.println(s);

        System.out.println(str.indexOf('k'));
        String s1 = "abc";
        String s2 = "rty";
        System.out.println(s1.concat(s2));
    }
}

 */
/*
public class Main{
    public static void main(String args[]){
        String str="abcd";
        for(int i=0 ;i<=3;i++){
            for(int j=i+1;j<=4;j++){
                System.out.print(str.substring(i,j)+" ");
            }
            System.out.println();
        }

    }
}
 */
//interning
/*
public class Main{
    public static void main(String args[]){
        String str="hello";
        String gtr="hello";
        gtr="mello";
        System.out.println(gtr);
    }
}
 */
//bubble sort
/*
public class Main{
   static  void bubbleSort(int[]a){
      int  n =a.length;
        for(int i=0;i<n-1;i++){
            boolean swap=true;
            for(int j=0;j<n-i-1;j++){
                if(a[j]>a[j+1]){
                     //swap(a[j],a[j+1]);
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                     swap=true;
                }
            }
        }
    }
    public static void main(String args[]){
        int[]a={2,3,4,5};
        bubbleSort(a);
        for(int i:a){
            System.out.println(i+" ");
        }
   }
}

 */
//SELECTION SORT
/*
public class Main{
static void selectionSort(int[] arr){
    int n= arr.length;
    for(int i=0;i<n-1;i++){
        int min_index=i;
        for(int j=i+1;j<n;j++){
            if(arr[j]<arr[min_index]){
                min_index=j;
            }
        }
        if(min_index!=i) {
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
    }
}
    public static void main(String args[]){
int[] arr={6,7,8,9};
selectionSort(arr);
for(int i=0;i<arr.length;i++){
    System.out.println(arr[i]+" ");
}


    }
}

 */
//insertion set
/*
public class Main{
    static void insertionSort(int[] a){
        int n=a.length;
        for(int i=1;i<n;i++){
            int j=i;
            while(j>0&&a[j]<a[j-1]){
                int temp=a[j];
                a[j]=a[j-1];
                a[j-1]=temp;
                j--;
            }
        }
    }
    public static void main(String arg[]){
int []a={2,4,5,7,8};

    }
}

 */
//given an array move all 0's to the end of its while maintaining the relative order of the non zero elementspublic
//exmple of bubble sort
/*
public class Main{
    static void bubbleSort(int[]arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j <n-i-1;j++){
                if(arr[j]==0&&arr[j+1]!=0){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }

            }
        }
    }
    public static void main(String args[]){
        int[]arr={7,0,9,9,8,0,5,0};
        int n= arr.length;
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
            bubbleSort(arr);
        }
    }
}

 */
//example on selection sort
//comparing the string by alphabets arrange  in sequence
/*
public class Main {
    static void selection(String[] fruits){
        int n=fruits.length;
        for(int i=0;i<n-1;i++){
            int min_index=i;
            for(int j=i+1;j<n;j++){
                if(fruits[j].compareTo(fruits[min_index])<0){
                    min_index=j;
                }
            }
            //swap

                String temp = fruits[i];
                fruits[i] = fruits[min_index];
                fruits[min_index] = temp;

        }
    }
    public static void main(String args[]){
        String[] fruits={"mango","papaya","apple","kiwi"};
        int n=fruits.length;
        for(int i=0;i<n;i++){
            System.out.println(fruits[i]);
        }
selection(fruits);
    }

}

 */
/*
public class Main {
    public static void main(String[] args) {
        String[] fruits = {"Mango", "Apple", "Banana", "Cherry", "Grapes"};

        // Selection Sort Algorithm
        int n = fruits.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (fruits[j].compareTo(fruits[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            // Swap the found minimum element with the first element
            String temp = fruits[i];
            fruits[i] = fruits[minIndex];
            fruits[minIndex] = temp;
        }

        // Display the sorted array
        System.out.println("Sorted fruits in lexicographical order:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
 */
//binary serach tree
/*

public class Main {
    public static int binarySearch(int[] arr, int target) {
        int n = arr.length;
        int start = 0;
        int end = n - 1;
       // int mid = left + (right - left) / 2;
        while (start <= end) {
int mid = start + (end - start) / 2;

            if (target == arr[mid]) {
                return mid;
            } else if (arr[mid] > target) {
                end=mid-1;
            } else {
                 start=mid+1;
            }

        }
        return -1;
    }

    public static void main(String args[]) {
        int[] A = {2, 4, 5, 6, 7, 8, 9, 10};
        int target = 9;
        int result = binarySearch(A, 9);
        if (result != -1) {
            System.out.println("found" + result);
        }
            else{
                System.out.println("not found");
            }
            }

        }

 */
        //reversed binary search tree
/*
public class Main{
    static boolean recBinarySearch(int[]a,int st,int end,int val){
        if(st>end)return false;
        int  mid=(st+end)/2;
        if(a[mid]==val) {
            return true;
        }
        else if(val<a[mid])
            return recBinarySearch(a,st,mid-1,val);
        else
            return recBinarySearch(a,mid+1,end,val);
    }
    public static void main(String args[]){
int[]a={2,4,5,6,7,8,9};
int target=0;
while(target!=10){
    System.out.println(" exits in arr \n"+recBinarySearch(a,0,a.length-1,target));
    System.out.println();
    target++;
}

    }
}

 */
// find the first occurance of a given element
/*
public class Main {
    public static int firstOccurrence(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                result = mid;  // Store result
                high = mid - 1; // Move left to find first occurrence
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3, 4, 5};
        int target = 2;
        int index = firstOccurrence(arr, target);
        System.out.println("First occurrence of " + target + " is at index: " + index);
    }
}

 */
//find square root
/*
public class Main{
    static int sqrt(int x){
        int st=0; int end=x;
        int ans=-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            int val=mid*mid;
            if(val==x){
                return mid;

            }else if(val<x){
                ans=mid;
                st=mid+1;

            }
            else{
                end=mid-1;
            }
        }
        return ans;
    }
    public static void main(String args[]){
        int x=24;
        System.out.println(sqrt(x));

    }
}

 */
//rotated binary search tree
//find minimum index
/*
public class Main{
    public static int rotateBst(int[]A){
   int n=A.length;
   int st=0;
   int end=n-1;
   int ans=-1;
   while(st<=end){
       int mid=st+(end-st)/2;
       if
      (A[mid]<=A[n-1]){
           ans=mid;
           end=mid-1;
       }else{
           st=mid+1;

       }
   }
   return ans;
    }
    public static void main(String args[]){
        int[]arr={3,4,5,6,7,8,9,1,2};

        System.out.println(rotateBst(arr));
    }
}

 */
//given the array and an integer target return the index
/*
public class Main{
    public static int rotateBST(int []A,int target){
        int st=0;
        int n=A.length;
        int end=n-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(A[mid]==target){
                return mid;
            } else if (A[mid]>st) {
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int[]arr={4,5,6,7,1,2,3};
        int val=7;
        int index=rotateBST(arr,val);
        System.out.println(index);
    }
}

 */
//search elements in rotated sorted array eith duplicate elements return true if element is found
/*
public class Main{
    public static boolean search(int[]a,int target){
        int st=0;int end=0;
        int n=a.length;
        while(st<=end){
            int mid=st +(end-st)/2;
            if(a[mid]==target)return true;
            if(a[st]==a[mid]&&a[end]==a[mid]){
                ++st;
                --end;
            }
            else if(mid<=a[end]){
                if(target>a[mid]&&a[end]==a[mid]){
                    st=mid+1;
                }else{
                    end=mid-1;
                }
            }
            else{
                if(target>=a[st]&&target<a[mid]){
                    end=mid-1;
                }else{
                    st=mid+1;
                }
            }
        }
        return false;
    }
    public static void main(String args[]){
        int []arr={2,3,1,1,1,1,1};
        int val=3;
        System.out.println(search(arr,val));

    }
}

 */
// target index
/*
public class Main {
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Check which half is sorted
            if (nums[left] <= nums[mid]) { // Left half is sorted
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else { // Right half is sorted
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1; // Element not found
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 7;
        System.out.println(search(nums, target)); // Output: 4
    }
}

 */
//Find the target value in 2D Array.
/*

public class Main{
    public static Boolean  search(int[][]a,int target){
        int n=a.length;
        int m=a[0].length;
        int st=0; int end=n*m-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            int midElt=a[mid/m][mid%m];
            if(midElt==target) return true;
            if(target<midElt){
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return false;
    }
    public static void main(String args[]){
int[][]arr={{1,2,3},{2,3,4},{4,5,6},{3,5,6}};
int val=5;
        System.out.println(search(arr,val));
    }
}

 */
//peak index in mountain array
/*public class Main{
    public static int peakIndex(int[] a){
        int st=0;
       int end=a.length-1;
       int ans=-1;
       while(st<=end){
           int mid=st+(end-st)/2;
           if(a[mid]<a[mid+1]){
               ans=mid+1;
               st=mid+1;

           }else{
               end=mid-1;
           }
       }
       return ans;

    }
    public static void main(String args[]){
int[]arr={2,4,10,7,3,1,0};
        System.out.println(peakIndex(arr));
    }
}

 */
//reverse number
  /* public class Main{
    public static void main(String arg[]){
        int ans=0;
        int n=2456;
        while(n>0){
            ans =ans*10 +n%10;
            n/=10;
        }
        System.out.println(ans);
    }
   }

   */
//reverse no
/*
 public class Main{
     public static void main(String args[]){
         int ans=0;
         int n=1-2+3-4+5-6+7;
         for(int i=0;i<=n;i++){
             if(n%2==0){
                 ans-=i;
             }else{
                 ans+=i;
             }

         }
        System.out.println(ans);
    }
}

 */
//factorial no
/*
public class Main{
    public static void main(String args[]){
        int fact=1;
        int n=5;
        for(int i=1;i<=n;i++){
            fact*=i ;
            System.out.println(fact);
        }

    }
}

 */
//input of data
/*

public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
       // int n=sc.nextInt();
        //System.out.println("print ");
       // int n=sc.nextInt();
        int [] arr=new int [4];

        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
            //System.out.println(arr[i]);
            //arr[i]=sc.nextInt();

        }
        int [] arr_2=arr;
        for(int i=0;i< arr_2.length;i++){
            System.out.println("array "+arr_2[i]);
        }

    }
}

 */
// time and space complexity








