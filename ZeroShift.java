import java.util.Arrays;

public class ZeroShift {

    public static void main(String[] args) {

        int[] arr = {0, 1, 0, 12, 3};

        int pos = arr.length - 1;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] != 0) {
                arr[pos] = arr[i];
                pos--;
            }
        }

        while (pos >= 0) {
            arr[pos] = 0;
            pos--;
        }

        System.out.println(Arrays.toString(arr));
    }
}
