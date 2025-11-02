package graph.scc;

import common.Edge;
import common.Graph;
import java.util.*;

public class CondensationGraph {
    public static Graph build(Graph g, int[] comp, int comps) {
        Graph dag = new Graph(comps, true);
        Set<Long> seen = new HashSet<>();

        for (int u = 0; u < g.n; u++) {
            int cu = comp[u];
            for (Edge e : g.adj.get(u)) {
                int cv = comp[e.v()];
                if (cu != cv) {
                    long key = (((long) cu) << 32) | (cv & 0xffffffffL);
                    if (seen.add(key)) dag.addEdge(cu, cv, e.w());
                }
            }
        }
        return dag;
    }
}
