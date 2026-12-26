import java.util.*;
public class maxSubarray {
    public int maxsubarray(int[] nums) {
        int maxsum=nums[0];
        int currsum=nums[0];
        for(int i=0;i<nums.length;i++) {
            currsum=Math.max(nums[i],currsum+nums[i]);
            maxsum=Math.max(currsum,maxsum);
        }
        return maxsum;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++) {
            nums[i]=sc.nextInt();
        }
        maxSubarray ms=new maxSubarray();
        int result=ms.maxsubarray(nums);
        System.out.println("Maximum subarray sum: " + result);
    }
}
