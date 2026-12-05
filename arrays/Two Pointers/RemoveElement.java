import java.util.*;
public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int i=0;
        int j=0;
        while(i<nums.length) {
            if(nums[i]!=val) {
                nums[j]=nums[i];
                j++;
            }
            i++;
        }
        return j;
   }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++) {
            nums[i]=sc.nextInt();
        }
        int val=sc.nextInt();
        RemoveElement re=new RemoveElement();
        int newLength=re.removeElement(nums,val);
        System.out.println("New length: "+newLength);
    }
}
