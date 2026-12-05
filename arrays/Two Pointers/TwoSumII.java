import java.util.*;
public class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int left=0;
        int right=numbers.length-1;
        while(left<right) {
            int sum=numbers[left]+numbers[right];
            if(sum==target) {
                return new int[]{left+1,right+1};
            }
            else if(sum<target) {
                left++;
            }
            else{
                right--;
            }
        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] numbers=new int[n];
        for(int i=0;i<n;i++) {
            numbers[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        TwoSumII ts=new TwoSumII();
        int[] result=ts.twoSum(numbers,target);
        for(int i=0;i<result.length;i++) {
            System.out.print(result[i]+" ");
        }
       // System.out.println(Arrays.toString(result));
    }
}
