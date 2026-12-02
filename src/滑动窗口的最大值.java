import java.util.LinkedList;

public class 滑动窗口的最大值 {
    public static void main(String[] args) {

    }
}
class Solution3 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if( k==1 || nums.length<=1) return nums;
        LinkedList<Integer> queue=new LinkedList<>();
        int[] res=new int[nums.length-k+1];
        int index=0;
        for(int i=0;i<nums.length;i++){
            //入
            while(queue.size()!=0 && nums[queue.peekLast()]<nums[i]){
                queue.pollLast();
            }
            queue.addLast(i);
            //出
            if(i-queue.peek()+1>k){
                queue.pollFirst();
            }
            //结算答案
            if(i>=k-1){
                res[index++]=queue.peek();
            }
        }
        return res;
    }
}

