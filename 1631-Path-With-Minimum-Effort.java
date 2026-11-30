import java.util.*;

class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length, n = heights[0].length;
        int[][] dist = new int[m][n];
        for (int i = 0; i < m; i++) Arrays.fill(dist[i], Integer.MAX_VALUE);
        dist[0][0] = 0;

        // heap = [row, col, effort]
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        heap.offer(new int[]{0, 0, 0});

        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            int r = top[0], c = top[1], e = top[2];
            if (e > dist[r][c]) continue; // same stale check as your code

            if (r == m-1 && c == n-1) return e; // reached target

            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                // KEY: effort = max so far, not sum
                int newEffort = Math.max(e, Math.abs(heights[nr][nc] - heights[r][c]));
                if (newEffort < dist[nr][nc]) {
                    dist[nr][nc] = newEffort;
                    heap.offer(new int[]{nr, nc, newEffort});
                }
            }
        }
        return 0;
    }
}