import java.util.*;
class Solution {
    public int calPoints(String[] ops){
        Deque<Integer> st=new ArrayDeque<>();
        for(String op:ops){
            switch(op){
                case "C"->st.pop();
                case "D"->st.push(st.peek()*2);
                case "+"->{int b=st.pop();int a=st.peek();st.push(b);st.push(a+b);}
                default->st.push(Integer.parseInt(op));
            }
        }
        int t=0;for(int x:st)t+=x;return t;
    }
}