import java.util.HashSet;
public class longestslidingQ1 {
    public static void main(String[] args) {
        String s = "ababbbc";
        HashSet<Character> Set = new HashSet<>();
        int left = 0;
        int maxLen = 0;
        for(int right = 0; right <s.length(); right++){
            while(Set.contains(s.charAt(right))){
                Set.remove(s.charAt(left));
                left++;
            }
            Set.add(s.charAt(right));
            maxLen = Math.max(maxLen , right - left +1);

        }
        System.out.println(maxLen);
           
        }
    }
