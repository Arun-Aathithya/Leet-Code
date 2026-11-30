class Solution {
    public int[] gardenNoAdj(int n, int[][] paths) {
        List<List<Integer>> g = new ArrayList<>();
        for(int i=0;i<n;i++) g.add(new ArrayList<>());
        for(int[] p: paths){
            g.get(p[0]-1).add(p[1]-1);
            g.get(p[1]-1).add(p[0]-1);
        }
        int[] color = new int[n];
        for(int u=0;u<n;u++){
            boolean[] used = new boolean[5];
            for(int v: g.get(u)) used[color[v]] = true;
            for(int c=1;c<=4;c++) if(!used[c]){ color[u]=c; break; }
        }
        return color;
    }
}