import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Solution1 {
    public List<Integer> findAnagrams(String s, String p) {
        // 滑动窗口
        List<Integer> res=new ArrayList<>();
        if(p.length()>s.length()) return  res;

        int[] sw=new int[27];
        int[] pw=new int[27];
        for(int i=0;i<p.length();i++){
            pw[p.charAt(i)]+=1;
            pw[s.charAt(i)]+=1;
        }

        if(isxiangtong(sw,pw,p)) res.add(0);
        for(int i=p.length();i<s.length();i++){
            sw[s.charAt(i)]+=1;
            sw[s.charAt(i-p.length())]-=1;
            if(isxiangtong(sw,pw,p)) res.add(i);
        }
        return res;
    }
    public static boolean isxiangtong(int[] sw,int[] pw,String p){
        for(int i=0;i<p.length();i++){
            if(sw[p.charAt(i)]!=pw[p.charAt(i)]){
                return false;
            }
        }
        return true;
    }
}