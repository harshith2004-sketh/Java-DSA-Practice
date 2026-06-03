public class leetcode2078 {
    public static void main(String[]args){
        int[] arr = {1,8,3,8,3};
        int n = arr.length;
        int max = 0;
        for(int i=0;i<n-1;i++){
            if(arr[i] != arr[n-1]){
                max = Math.max(n-1-i , max);
            }
        }
        for(int i=n-1;i>=0;i--){
            if(arr[i]!= arr[0]){
                max = Math.max(max , i);
            }
        }
        System.out.println(max);
    }
}