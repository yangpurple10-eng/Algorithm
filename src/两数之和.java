import java.util.*;

public class 两数之和 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输出你的数组");
        List<Integer> l=new ArrayList<>();
        while(sc.hasNext()){
            l.add(sc.nextInt());
        }
        int[]arr =new int[l.size()];
        for(int i=0;i<arr.length;i++){
            arr[i]=l.get(i);
        }
        int targrt=sc.nextInt();
        int res[]=twoSum(arr,targrt);
        System.out.println(res);
    }
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            if(map.containsKey(target-nums[i])) {
                return new int[]{map.get(target-nums[i]),i};
            }
            map.put(nums[i], i);
        }
        return new int[0];
    }
}
