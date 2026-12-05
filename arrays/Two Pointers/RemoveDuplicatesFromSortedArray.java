import java.util.*;
public class RemoveDuplicatesFromSortedArray {
    public int removeDuplicates(int[] nums) {
        if(nums.length==0) {
            return 0;
        }
        int i=0;
        int j=i+1;
        while(j<nums.length) {
            if(nums[i]!=nums[j]) {
                i++;
                nums[i]=nums[j];
            }
            j++;
        }
        return i+1;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++) {
            nums[i]=sc.nextInt();
        }
        RemoveDuplicatesFromSortedArray rdsa=new RemoveDuplicatesFromSortedArray();
        int newLength=rdsa.removeDuplicates(nums);
        System.out.println("New length: "+newLength);
    }
}
