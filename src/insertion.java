public class insertion {
    static void insert(int[] a){
        int n=a.length;
        for(int i=1;i<n;i++){
            int j=i;
            while(j>0 && a[j]<a[j-1]){
                int temp=a[j];
                a[j]=a[j-1];
                a[j-1]=temp;
                j--;
            }
        }
    }
    public static void main(String[] args) {
int []a={5,3,7,8,3,9};
int n= a.length;
insert(a);
for(int i:a){
    System.out.println(i);
}

    }
}
