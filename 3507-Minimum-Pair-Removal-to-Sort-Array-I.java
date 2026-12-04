import java.util.*;
class Solution {
    public int minimumPairRemoval(int[] nums){
        List<Integer> list=new ArrayList<>();
        for(int x:nums) list.add(x);
        int ops=0;
        while(!isSorted(list)){
            int idx=0,min=Integer.MAX_VALUE;
            for(int i=0;i<list.size()-1;i++){
                int s=list.get(i)+list.get(i+1);
                if(s<min){min=s;idx=i;}
            }
            list.set(idx,min);list.remove(idx+1);ops++;
        }
        return ops;
    }
    private boolean isSorted(List<Integer> l){
        for(int i=1;i<l.size();i++) if(l.get(i)<l.get(i-1)) return false;
        return true;
    }
}