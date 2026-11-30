import java.util.*;
class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<=n;i++) graph.add(new ArrayList<>());
        for(int[] e: dislikes){
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }
        int[] color = new int[n+1];
        for(int s=1;s<=n;s++){
            if(color[s]!=0) continue;
            color[s]=1;
            Queue<Integer> q = new ArrayDeque<>();
            q.offer(s);
            while(!q.isEmpty()){
                int u=q.poll();
                for(int v: graph.get(u)){
                    if(color[v]==color[u]) return false;
                    if(color[v]==0){
                        color[v]=-color[u];
                        q.offer(v);
                    }
                }
            }
        }
        return true;
    }
}