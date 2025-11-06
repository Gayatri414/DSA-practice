public class quick {
    static void swap(int [] arr,int x,int y){
        int temp= arr[ x];
        arr[x]=arr[y];
        arr[y]= temp;

    }
    static int partition(int[] arr,int st,int end){
        int pivot=arr[st];
        int count=0;
        for(int i=st+1;i<=end;i++) {
            if (arr[i] <= pivot) {
                count++;
            }
        }
            int pivotInd=st+count;
            swap(arr,st,pivotInd);
               int i=st; int j=end;
            while(i<pivotInd&& j> pivotInd){
                while(arr[i]<=pivot) i++;
                while(arr[j]>pivot) j--;

                if(i<pivotInd&& j>pivotInd){
                    swap(arr,i,j);
                    i++;
                    j--;
                }
            }

        return pivotInd;
    }
    static void quickSort(int [] arr,int st,int end){
if(st>=end) return;
int pi=partition(arr,st,end);
quickSort(arr,st,pi-1);
quickSort(arr,pi+1,end);
    }

    public static void main(String[] args) {
int [] arr={5,7,8,2,3,4};
       // for(int val:arr){
            //System.out.println("val" +val);
     //   }
        quickSort(arr,0,arr.length-1);
        for(int i:arr){
            System.out.println(i);
        }

    }
}
