// ...existing code...
import java.util.Arrays;

public class leetcode1299 {
    public static void main (String[]args){
        int [] arr = {17,18,5,4,6,1};
        int n = arr.length;
        int rightmax = -1;
        for(int i=n-1;i>=0;i--){
            int temp = arr[i];
            arr[i] = rightmax;
            rightmax = Math.max(rightmax , temp);
        }
        System.out.println(Arrays.toString(arr));
    }
}