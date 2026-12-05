import java.util.*;
public class RemoveZeroes {
    public int removeZeroes(int[] nums) {
        int i=0;
        int j=i+1;
        while(j<nums.length) {
            if(nums[i]==0 && nums[j]!=0) {
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
            }
            else if(nums[i]!=0) {
                i++;
            }
            j++;
        }
        return i;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++) {
            nums[i]=sc.nextInt();
        }
        RemoveZeroes rz=new RemoveZeroes();
        int newLength=rz.removeZeroes(nums);
        System.out.println("New length: "+newLength);
    }
}
