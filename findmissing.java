public class findmissing {
    public static void main(String[]args){
        int [] nums = {1,2,3,5,6};
        int n =6;
        int sum =0;
        int total = n*(n+1)/2;
        for(int i=0;i<nums.length;i++){
            sum = sum + nums[i];
        }
        System.out.println(total - sum);
    }
    
}
