/*
public class selection {

    static void selectionSort(int [] arr){
        int n=arr.length;
        for( int i=0;i<n-1;i++){
            int min_index=i;
            for(int j=i+1; j<n;j++){
                if(arr[j]<arr[min_index]){
                    min_index=j;
                }


            }
            int temp=arr[min_index];
            arr[min_index]=arr[i];
            arr[i]=temp;
        }


    }
    public static void main(String[] args) {
        int [ ] arr={3,6,7,8,9,4};
        selectionSort(arr);
        for(int i:arr){
            System.out.println(i);
        }
    }
}
*/
// given a array of names of the fruits; you are supposed to sort it in lexiographical order using in selection sort
//input=papaya,lime ,watermelon,apple,mango,kiwi
// output= apple kiwi,lime,mango,papaya,watermelon
public class selection{
    static void sortFruit(String []fruits){
        int n= fruits.length;
        for(int i=0;i<n-1;i++){
            int min_index=i;
            for(int j=i+1;j<n;j++){
                if(fruits[j].compareTo(fruits[min_index])<0) {
                    min_index = j;
                }
            }
            //swap fruits[min_index],fruits[i]
            String temp= fruits[min_index];
            fruits[min_index]=fruits[i];
            fruits[i]=temp;

        }

    }
    public static void main(String[] args) {
        String[] fruits={"kiwi","apple","papaya","mango"};
        sortFruit(fruits);
        for(String s:fruits){
            System.out.println(s);
        }
    }
}

