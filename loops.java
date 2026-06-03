import java.util.*;
public class loops {
    public static void main(String[]args){
        int num[]={0,1,2,3,4,5,6,43,2,1,1,35,6,7,8,12,423,1};
        int count =0;
        for(int i=0;i<num.length;i++){
            if(num[i]==5){
                count++;
            }
        }
        System.out.println(count );
    }
}
