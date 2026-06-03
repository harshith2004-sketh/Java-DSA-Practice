import java.util.*;
public class patterns2 {
    public static void main(String[]args){
        int n = 4;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print("  ");
            }
            for(int k=i;k>=0;k--){
                System.out.print((k+1)+" ");
            }
            for(int l=1;l<i+1;l++){
                System.out.print(l+1 +" ");
            }
            System.out.println();
        }
        
    }
}