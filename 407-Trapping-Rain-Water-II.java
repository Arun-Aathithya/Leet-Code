import java.util.*;
class Solution {
    public int trapRainWater(int[][] h){
        int m=h.length,n=h[0].length;
        boolean[][] seen=new boolean[m][n];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[2],b[2]));
        for(int r=0;r<m;r++){pq.offer(new int[]{r,0,h[r][0]});pq.offer(new int[]{r,n-1,h[r][n-1]});seen[r][0]=seen[r][n-1]=true;}
        for(int c=1;c<n-1;c++){pq.offer(new int[]{0,c,h[0][c]});pq.offer(new int[]{m-1,c,h[m-1][c]});seen[0][c]=seen[m-1][c]=true;}
        int w=0;int[][] d={{1,0},{-1,0},{0,1},{0,-1}};
        while(!pq.isEmpty()){
            int[] cell=pq.poll();
            for(int[] dd:d){
                int r=cell[0]+dd[0],c=cell[1]+dd[1];
                if(r<0||c<0||r>=m||c>=n||seen[r][c]) continue;
                seen[r][c]=true;
                w+=Math.max(0,cell[2]-h[r][c]);
                pq.offer(new int[]{r,c,Math.max(h[r][c],cell[2])});
            }
        }
        return w;
    }
}