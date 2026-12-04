import java.util.*;
class Solution {
    public int numRabbits(int[] answers){
        Map<Integer,Integer> f=new HashMap<>();
        for(int x:answers) f.merge(x,1,Integer::sum);
        int t=0;
        for(var e:f.entrySet()){
            int g=e.getKey()+1,c=e.getValue();
            t+=((c+g-1)/g)*g;
        }
        return t;
    }
}