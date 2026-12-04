import java.util.*;
class Solution {
    public int largestRectangleArea(int[] heights){
        Deque<Integer> st=new ArrayDeque<>();
        int best=0;
        for(int i=0;i<=heights.length;i++){
            int h=i==heights.length?0:heights[i];
            while(!st.isEmpty()&&heights[st.peek()]>h){
                int hh=heights[st.pop()];
                int left=st.isEmpty()?-1:st.peek();
                best=Math.max(best,hh*(i-left-1));
            }
            st.push(i);
        }
        return best;
    }
}