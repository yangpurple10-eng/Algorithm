import java.util.Arrays;

public class 合并区间 {
    public static void main(String[] args) {

    }
}
class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        int[][] res=new int[intervals.length][2];
        int start=intervals[0][0];
        int end=intervals[0][1];
        int j=0;
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<=end){
                end=Math.max(intervals[i][1],end);
            }else {
                res[j][0] = start;
                res[j][1] = end;
                j += 1;
            }
        }
        return res;
    }
}
