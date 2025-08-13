import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {3,35,99,22,33,209,55,16,180,76};
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int tmp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = tmp;
            System.out.println(Arrays.toString(arr));
        }
    }
}
