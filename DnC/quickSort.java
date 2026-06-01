package DnC;

public class quickSort {

    public static void quickSort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
        // last element
        int pIdx = partition(arr, si, ei);
        quickSort(arr, si, pIdx - 1);// left
        quickSort(arr, pIdx + 1, ei); // right

    }

    public static void printArr(int arr[]) {
        // safe print: iterate while i < arr.length
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        // alternatively: System.out.println(Arrays.toString(arr));
    }

    public static int partition(int arr[], int si, int ei) {
        int pivot = arr[ei];
        int i = si - 1;// to make place for els smaller then pivot

        for (int j = si; j < ei; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        i++;
        int temp = pivot;
        arr[ei] = arr[i];// idhr pivot = arr[i] nhi likhna kyunki pivot toh ek variable hai
        arr[i] = temp;// reason call by value hota hai java me .... calll by refrence hota hai arrays
                      // me lakin concept yehi hai
        return i;
    }

    public static void main(String[] args) {
        int arr[] = { 6, 3, 9, 8, 2, 5 };
        quickSort(arr, 0, arr.length - 1);
        printArr(arr);
    }
}
