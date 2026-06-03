import java.util.*;
public class palindrome {
    public static void main(String[]args){
        boolean palindrome =true;
        String s = "madam";
        int n = s.length();
        for(int i=0;i<n/2;i++){
           if( s.charAt(i) != s.charAt(n -i -1)){
            palindrome = false;
            break;
          }
        }
        if(palindrome){
            System.out.println("YEs");
        }else{
            System.out.println("NO");
        }
        
        
    }
}
