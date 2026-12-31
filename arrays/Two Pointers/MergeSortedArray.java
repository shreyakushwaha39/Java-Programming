import java.util.*;
public class MergeSortedArray {
    public int[] merge(int[] nums1, int m, int[] nums2, int n) {
        int i=0, j=0;
        int id=0;
        int[] temp=new int[m+n];
        while(i<m && j<n) {
            if(nums1[i] <= nums2[j]) {
                temp[id++] = nums1[i++];
            }
            else {
                temp[id++] = nums2[j++];
            }
        }
        while(i<m) {
            temp[id++] = nums1[i++];
        }
        while(j<n) {
            temp[id++] = nums2[j++];
        }
        return temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MergeSortedArray msa = new MergeSortedArray();
        int m = sc.nextInt();
        int[] nums1 = new int[m];
        for (int i = 0; i < m; i++) {
            nums1[i] = sc.nextInt();
        }
        int n = sc.nextInt();
        int[] nums2 = new int[n];
        for (int i = 0; i < n; i++) {
            nums2[i] = sc.nextInt();
        }
        int[] merged = msa.merge(nums1, m, nums2, n);
        System.out.print("Merged Array: ");
        for (int num : merged) {
            System.out.print(num + " ");
        }
    }
}
