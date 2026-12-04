import java.util.*;
public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase().replaceAll("[^a-z0-9]","");
        int left=0;
        int right=s.length()-1;
        while(left<right) {
            if(s.charAt(left)!=s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ValidPalindrome vp=new ValidPalindrome();
        String s=sc.nextLine();
        boolean result=vp.isPalindrome(s);
        System.out.println(result);
    }
}
