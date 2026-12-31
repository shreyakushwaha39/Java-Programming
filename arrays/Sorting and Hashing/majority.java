import java.util.*;
public class majority {
    public int majorityElement(int[] nums) {
        int count=0;
        int result=0;
        for(int num: nums) {
            if(count==0) {
                result=num;
            }
            if(num==result) {
                count++;
            }
            else {
                count--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        majority maj = new majority();
        int result = maj.majorityElement(nums);
        System.out.println("Majority Element: " + result);
    }
}
