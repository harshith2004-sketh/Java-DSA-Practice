public class leetcode2016 {
     public static void main(String[] args){
        int arr[] = {7,1,5,3};
        int n = arr.length;
        int maxdiff = -1;
        int leftmin = arr[0];
        for(int i=1;i<n;i++){
            int val = arr[i];
            if(leftmin<val){
                maxdiff = Math.max(maxdiff , val-leftmin);
            }
            leftmin = Math.min(leftmin , val);
        }
        System.out.println(maxdiff);
    }
}

