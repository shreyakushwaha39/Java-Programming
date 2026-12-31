import java.util.*;
public class FindAllNumbersDisappearedInAnArray {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
        }   
        for(int i=1; i<=nums.length; i++) {
            if(!set.contains(i)) {
                list.add(i);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        FindAllNumbersDisappearedInAnArray finder = new FindAllNumbersDisappearedInAnArray();
        List<Integer> result = finder.findDisappearedNumbers(nums);
        System.out.print("Disappeared Numbers: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
