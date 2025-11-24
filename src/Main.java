public class Main {
    public static void main(String[] args) {

        int[] mergeSortArr = { 1, 3, 5, 7, 9, 2, 4, 6, 8 };

        System.out.println();
        System.out.println("============ MERGE SORT ============");
        System.out.print("Data Awal: ");
        printArray(mergeSortArr);

        mergeSort(mergeSortArr, 0, mergeSortArr.length - 1);
        System.out.print("\nData terurut: ");
        printArray(mergeSortArr);
        System.out.println();
        System.out.println("=".repeat(45));

        int[] countingSortArr = { 1, 3, 5, 7, 9, 2, 4, 6, 8 };
        System.out.println("\n============ COUNTING SORT ============");
        System.out.print("Data Awal: ");
        printArray(countingSortArr);

        countingSort(countingSortArr);
        System.out.print("\nData terurut: ");
        printArray(countingSortArr);
        System.out.println();
        System.out.println("=".repeat(45));
    }

    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.print("]");
    }

    public static void mergeSort(int[] arr, int left, int right) {
        if (arr == null || left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int n = right - left + 1;
        int[] temp = new int[n];

        for (int i = left; i <= right; i++) {
            temp[i - left] = arr[i];
        }

        int i = 0;
        int j = mid - left + 1;
        int k = left;

        while (i <= mid - left && j < n) {
            if (temp[i] >= temp[j]) {
                arr[k] = temp[i];
                i++;
            } else {
                arr[k] = temp[j];
                j++;
            }
            k++;
        }

        while (i <= mid - left) {
            arr[k] = temp[i];
            k++;
            i++;
        }
    }

    public static void countingSort(int[] arr){
        if ( arr == null || arr.length < 2) {
            return;
        }

        int n = arr.length;

        int max = arr[0];
        for (int x : arr) {
            if (x > max) {
                max = x;
            }
        }

        int[] count = new int[max + 1];
        for (int x : arr) {
            count[x]++;
        }

        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

        int[] output = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }

        for (int i = 0; i < n; i++) {
            arr[i] = output[n - 1 - i];
        }
    }
}
