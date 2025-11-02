package graph.topo;

import common.Graph;
import common.Metrics;
import java.util.*;

public class TopologicalSort {
    public static List<Integer> kahn(Graph dag, Metrics M) {
        int n = dag.n;
        int[] indeg = new int[n];

        for (int u = 0; u < n; u++)
            for (var e : dag.adj.get(u))
                indeg[e.v()]++;

        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++)
            if (indeg[i] == 0) { q.add(i); M.pushes++; }

        List<Integer> order = new ArrayList<>(n);
        long t0 = System.nanoTime();

        while (!q.isEmpty()) {
            int u = q.removeFirst(); M.pops++;
            order.add(u);
            for (var e : dag.adj.get(u)) {
                if (--indeg[e.v()] == 0) { q.add(e.v()); M.pushes++; }
            }
        }

        M.nsTime = System.nanoTime() - t0;
        if (order.size() != n)
            throw new IllegalStateException("Graph is not a DAG");

        return order;
    }
}
