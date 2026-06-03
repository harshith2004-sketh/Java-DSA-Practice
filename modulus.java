import java .util.*;
public class modulus {
    public static void main (String[]args){
        int num[] = {1,6,2,8,9,64,23,12};
        int count = 0;
        for(int i =0;i<num.length;i++){
            int temp = num[i];
            if(temp % 3 == 0 && temp % 2 == 0){
                count++;
        }
    }
    System.out.println(count);
}
}
