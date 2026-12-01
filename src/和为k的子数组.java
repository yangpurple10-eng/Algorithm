import java.util.HashMap;
import java.util.Scanner;

public class 和为k的子数组 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[]{1, 1, 1};
        int k = 2;
        Solution2 solution = new Solution2();
        System.out.println(solution.subarraySum(nums, k));
    }
}
class Solution2 {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;
        int res=0;
        //记住
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(map.containsKey(sum-k)){
                res+=map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return res;
    }
}