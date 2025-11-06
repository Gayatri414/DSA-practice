//digit digit sorting place value/position of digit in anumber

//package radix {
    public class radix{

        // A utility function to get maximum value in arr[]
        static int getMax(int[] arr) {
            int max = arr[0];
            for (int num : arr) {
                if (num > max)
                    max = num;
            }
            return max;
        }

        // A function to do counting sort based on digit represented by exp
        static void countSort(int[] arr, int exp) {
            int n = arr.length;
            int[] output = new int[n]; // Output array
            int[] count = new int[10]; // Since digits are 0-9

            // Count occurrences
            for (int i = 0; i < n; i++)
                count[(arr[i] / exp) % 10]++;

            // Change count[i] so it contains actual position
            for (int i = 1; i < 10; i++)
                count[i] += count[i - 1];

            // Build output array (Stable Sort)
            for (int i = n - 1; i >= 0; i--) {
                int index = (arr[i] / exp) % 10;
                output[count[index] - 1] = arr[i];
                count[index]--;
            }

            // Copy output back to arr[]
            for (int i = 0; i < n; i++)
                arr[i] = output[i];
        }

        static void radixSort(int[] arr) {
            int max = getMax(arr);
            // Do counting sort for every digit (exp = 1, 10, 100, ...)
            for (int place = 1; max / place > 0; place *= 10)
                countSort(arr, place);
        }

        public static void main(String[] args) {
            int[] arr = {170, 45, 75, 90, 802, 24, 2, 66};
            radixSort(arr);
            for (int num : arr)
                System.out.print(num + " ");
        }
    }


