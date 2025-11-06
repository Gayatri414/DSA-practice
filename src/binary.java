/*
public class binary {
    static boolean binarySearch(int []a,int target){
        int n=a.length;
        int st=0, end=n-1;
        while(st<end){
            int mid=(st+end)/2;
            if(target==a[mid]) return true;
            else if(target<a[mid])  end=mid-1;
            else  st=mid+1;
        }
        return false;
    }
    public static void main(String[] args) {
        int [] a={1,2,3,4,5,6};
        int target=5;
        System.out.println(binarySearch(a,target));
    }
}
 */
//recursive binary search algorithm
/*
public class binary{
    static boolean binarySearch(int[]a,int st,int end,int target){
        if(st>end) return false;
        int mid=(st+end)/2;
        if(target==a[mid]){
            return true;
        }
        else if(target<a[mid]){
            binarySearch(a,st,mid-1,target);
        }
        else{
            binarySearch(a,mid+1,end,target);
        }
        return false;
    }

    public static void main(String[] args) {
        int []a={1,2,3,4,6,7,8};
        int target=0;
        int n=a.length;
       //
        //binarySearch(a,0,n-1,target);
        while(target!=10){
            System.out.println(binarySearch(a,0,n-1,target));target++;
        }
    }
}
 */
// find the first occurance of a given element x given that given array is sorted if no occurance of x is found then return -1
//input=arr[2,5,5,5,5,5,6,6,8,9,9]
// output=1
/*
public class binary{

    static int firstOcc(int[]a,int x){
        int n=a.length;
        int st=-0,end=n-1;
        int fo=-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(a[mid]==x){
                fo=mid;
                end=mid-1;
            }else if(x<a[mid]){
                end=mid-1;

            }else{
                st=mid+1;
            }
        }
        return fo;
    }
    public static void main(String[] args) {
        int[]a={1,2,5,5,5,5,5,8,9};
        int target=5;
        System.out.println( firstOcc(a,target));
    }
}
 */
//find the square root of the given non negative value x,round it off too the nearest floor intger value
//input x=4
//output=2
/*
public class binary {
    static int squareRoot(int x){
        int st=0,end=x;
        int ans=-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            int val=mid*mid;
            if(val==x){
                return mid;
            }else if(val<x){
                ans=mid;
                st=mid+1;
            }else{
                end=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int x=25;
        System.out.println(squareRoot(x));
    }
}
 */
//rotated array
// rotaed sorted array is a sorted array on which rotation operation has been performed some number of times given a rotaed sorted array find the index of the mininmum element in the array follow o based indexing
//input=a[3,4,5,1,2]
//output=3
/*
public class binary {
    static int findMin(int[]a){
        int n=a.length;
        int st=0;int end=n-1;
        int ans=-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(a[mid]<=a[n-1]){
                ans=mid;
                end=mid-1;
            }else{
                st=mid+1;
            }

        }
        return ans;

    }
    public static void main(String[] args) {
        int []a={3,4,5,1,2};
        System.out.println(findMin(a));
    }
}
 */
// given the rotated array of integer which contains distinct elements and an integer target return the index of target of target if it is in the array otherwise return -1
//input= array[3,4,5,1,2] target=4
//output 1
/*
public class binary {
    static int search(int []a,int target){
        int st=0, end=a.length-1;
        int ans=-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(a[mid]==target){
                return mid;
            }
            else if(a[mid]<a[end]){
                if(target>a[mid]&& target<=a[end]){
                    st=mid+1;
                }else{
                    end=mid-1;
                }

            }else{;
                if(target>=a[st]&&target<a[mid]){
                    end=mid-1;
                }else{
                    st=mid+1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
int[]a={3,4,5,1,2};
int target=4;
        System.out.println(search(a,target));
    }
}
 */
// search element in rotated sorted array with duplicate elements return true if the element is found else return false
//input=[0,0,01,1,1,2,0,0,0] target=2
//output=true
/*
public class binary {
    static int duplicate(int[]a,int x){
        int n=a.length;
        int st=0,end=n-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(a[mid]==x){
                return mid;
            }
            else if(a[st]==a[mid]&&a[end]==mid){
                st++;
                end--;
            }else if(a[mid]<=a[end]){
                if(x>a[mid]&& x<=a[end]){
                    st=mid+1;
                } else{
                   end= mid-1;
                }
            } else {
                if(x>=a[st] && x<a[mid]){
                    end=mid-1;
                }else{
                    st=mid+1;
                }
            }
        } return -1;
    }

    public static void main(String[] args) {
        int []a={0,0,0,0,1,1,1,2,0,0,0};
  int target=2;
        System.out.println(duplicate(a,target));
    }
}
 */
//search target value in 2d integer matrix return true if found else return false
/*
public class binary {
    static boolean search(int[][]a,int target){
        //no of rows =n,no of columns= m

        int n=a.length,m=a[0].length ;
        int st=0,end=n*m-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            int midelt=a[mid/m][mid%m];
            if( midelt==target) return true;
            if(target<midelt){
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return false;


    }
    public static void main(String[] args) {
        int [][]a={{1,3,5,7},
                {10,11,16,20},
                {23,30,34,40}


        };
        int n=a.length;
        int target=50;
        System.out.println(search(a,target));

    }
}

 */
//peak mountain
/*
public class binary {
    static int peakIndex(int []a){
        int st=0,end=a.length-1;
        int ans =0;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(a[mid]<a[mid+1]){
                ans=mid+1;
                st=mid+1;
            }else{
                end=mid-1;
            }
        } return ans;
    }
    public static void main(String[] args) {
int []a={0,1,0};
        System.out.println(peakIndex(a));
    }
}
 */
public class binary {
    static int seaech(int[] a) {
        int n = a.length;
        int st = 0, end = n - 1;
        while (st <= end) {
            int mid = st + (end - st) / 2;
            if ((mid == 0 || a[mid] > a[mid - 1]) && (mid == n - 1 || a[mid] > a[mid + 1])) {
                return mid;
            }
            if (a[mid] < a[mid + 1]) {
                st = mid + 1;
            } else {
                end = mid - 1;
            }
            //   return -1;
        }
        return -1;

    }

    public static void main(String[] args) {
        int []a={1,2,3,4,7,8,5,6,9};
        System.out.println(seaech(a));
    }
}

