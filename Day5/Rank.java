
import java.util.*;

public class Rank {
    public static void main(String[] args) {
        int arr[] = {40, 10, 40, 30};

        int temp[] = arr.clone();

        Arrays.sort(temp);

        for (int i = 0; i < arr.length; i++) {
            int index = Arrays.binarySearch(temp, arr[i]);

            arr[i] = index + 1;
        }

        System.out.println(Arrays.toString(arr));
    }
}
