 /*public class bubbleSort {
static void bubbleSort(int[] a){
    int n= a.length;
    for(int i=0;i<n;i++){
        for(int j=0;j<n-i-1;j++){
            if(a[j]>a[j+1]){
                //swapping
                int temp=a[j];
                a[j]=a[j+1];
               a[j+1]=temp;

            }
        }
    }

}
    public static void main(String args[]){
int [] a={8,7,6,5,4};
int n= a.length;
        bubbleSort(a);
        for(int i:a){
            System.out.println(i);
        }
    }
}
 */
//optimize code
/*
public class bubbleSort {
    static void bubbleSort(int[] a){
        int n= a.length;
        for(int i=0;i<n;i++){
            boolean flag=false;
            for(int j=0;j<n-i-1;j++){
                if(a[j]>a[j+1]){
                    //swapping
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                     flag=true;

                }
                if(flag==false){
                    return;
                }
            }
        }

    }
    public static void main(String args[]){
        int [] a={8,7,6,5,4};
        int n= a.length;
        bubbleSort(a);
        for(int i:a){
            System.out.println(i);
        }
    }
}

 */
/*
import java.util.*;
public class bubbleSort{
    static void descending(int [] a){
        int n= a.length;
        for(int i=0;i<n;i++){
boolean flag=false;
            for(int j=0;j<n-1;j++){
               // swapping
                if(a[j]<a[j+1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    flag = true;
                }
            }
            if(flag==false){
                return;
            }
        }
    }
    public static void main(String[] args){
        int [] a={7,2,3,5,8,2};
        int n=a.length;
        descending(a);
        for(int i:a){
            System.out.println(i);
        }


    }
}

 */
//given an array arr move all 0 to the end if it while maintaing the relative order of the non zero elements
//input=050342
//output=534200
/*
public class bubbleSort {
    static void  zero(int []a){
        int n=a.length;
        for(int i=0;i<n;i++){
            boolean flag=false;
            for(int j=0;j<n-i-1;j++){
                if(a[j]==0&&a[j+1]!=0){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
int []a={0,8,9,0,4,0,6};
int n=a.length;
zero(a);
for(int i:a){
    System.out.println(i);
}
    }
}

 */