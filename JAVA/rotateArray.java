import java.util.Arrays;

public class rotateArray {
    
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int k = 2;

        rotateArray(arr, k);
    }

    public static void rotateArray(int[] arr, int k) {
        k = k % arr.length;
        int[] temp = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            temp[i] = arr[(i + k) % arr.length];
        }

        System.out.println(Arrays.toString(temp));
    }
}

