public class indicestargetQ2 {
    public static void main(String[]args){
        int [] nums = {1,4,6,9,13};
        int target = 21;
        boolean found = false;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1; j<nums.length;j++){
                if(nums[i] +nums[j]== target){
                    System.out.println( "[" +i + ", " +j +"]");
                    found = true;
                    
                }
            }
        }if(!found){
            System.out.println("TARGET NOT FOUND");
        }
    }

}
