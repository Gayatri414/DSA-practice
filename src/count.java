//non comparison
//range of number defined
//in place not

public class count {
    static int findMax(int[] arr) {
        int mx = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > mx) {
                mx = arr[i];
            }
        }
        return mx;
    }

    static void basicCounter(int[] arr) {
        int max = findMax(arr);
        int[] count = new int[max + 1];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }
        int k=0;
        for(int i=1;i<count.length;i++){
            for(int j=0;j<count[i];j++){
                arr[k++]=i;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {8, 9, 6, 4, 5};
        basicCounter(arr);
        for (int i : arr) {
            System.out.println(i);
        }
    }
}


