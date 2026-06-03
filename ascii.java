import java.util.*;
class ascii {
    public static void main(String[] args) {
        String s="zaz";
        int sum=0;
        for(int i=0;i<s.length()-1;i++){
            int res= Math.abs(s .charAt(i)-s.charAt(i+1));
            sum=sum+res;
            
        }
    System.out.println(sum);
    }
}