// Binary search example
public class Binarysearch {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int e = 7;

        int result = binary(arr, e);

        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }

    public static int binary(int[] arr, int e) {
        int q = 0;
        int w = arr.length - 1;

        while (q <= w) {
            int r = (q + w) / 2; 

            if (arr[r] == e) {
                return r;
            }
            if (arr[r] < e) {
                q = r + 1;
            } else {
                w = r - 1;
            }
        }
        return -1;
    }
}