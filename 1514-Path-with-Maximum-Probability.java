import java.util.*;

class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
        // 1. Build graph - UNDIRECTED, same as your code
        List<List<double[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0], v = edges[i][1];
            double p = succProb[i];
            graph.get(u).add(new double[]{v, p});
            graph.get(v).add(new double[]{u, p});
        }

        // 2. dist = max prob, init 0, start = 1.0
        double[] dist = new double[n];
        dist[start] = 1.0;

        // 3. MAX-heap (reverse order)
        PriorityQueue<double[]> heap = new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
        heap.offer(new double[]{start, 1.0});

        while (!heap.isEmpty()) {
            double[] top = heap.poll();
            int u = (int) top[0];
            double prob = top[1];
            if (prob < dist[u]) continue; // stale entry - flipped sign!

            if (u == end) return prob; // early exit

            for (double[] edge : graph.get(u)) {
                int v = (int) edge[0];
                double newProb = prob * edge[1];
                if (newProb > dist[v]) {
                    dist[v] = newProb;
                    heap.offer(new double[]{v, newProb});
                }
            }
        }
        return dist[end];
    }
}