package graph.dagsp;

import common.Graph;
import common.Metrics;
import java.util.*;

public class DagShortestPaths {

    public static class Result {
        public final int src;
        public final int[] dist, parent;
        public Result(int src, int[] dist, int[] parent){
            this.src = src; this.dist = dist; this.parent = parent;
        }
        public List<Integer> pathTo(int t){
            ArrayList<Integer> p = new ArrayList<>();
            if (dist[t] == Integer.MAX_VALUE) return p;
            for (int v = t; v != -1; v = parent[v]) p.add(v);
            Collections.reverse(p);
            return p;
        }
    }

    /** Кратчайшие пути по DAG (алгоритм по топологическому порядку) */
    public static Result shortestOnDag(Graph dag, List<Integer> topo, int src, Metrics M) {
        int n = dag.n;
        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        long t0 = System.nanoTime();
        for (int u : topo) {
            if (dist[u] == Integer.MAX_VALUE) continue;
            for (var e : dag.adj.get(u)) {
                int v = e.v();
                long cand = (long) dist[u] + e.w();
                if (cand < dist[v]) {
                    dist[v] = (int) cand;
                    parent[v] = u;
                    M.relaxations++;
                }
            }
        }
        M.nsTime = System.nanoTime() - t0;
        return new Result(src, dist, parent);
    }


    public static Result longestOnDagByInversion(Graph dag, List<Integer> topo, int src, Metrics M) {
        Graph inv = new Graph(dag.n, true);
        for (int u = 0; u < dag.n; u++)
            for (var e : dag.adj.get(u))
                inv.addEdge(u, e.v(), -e.w());
        return shortestOnDag(inv, topo, src, M);
    }
}
