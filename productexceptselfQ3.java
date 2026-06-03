import java.util.Arrays;
public class productexceptselfQ3 {
    public static void main(String[]args){
    int [] arr = {3,2,4,1,5};
    int [] result = new int[arr.length];
    for(int i=0;i<arr.length;i++){
        int product =1;
        for(int j=0;j<arr.length;j++){
            if(i != j){
                product = product * arr[j];
            }
        }
         result [i] = product;
    }
    System.out.println(Arrays.toString(result));
}
}
