package graph.scc;

import common.Graph;
import common.Metrics;
import java.util.*;

public class TarjanSCC {
    private final Graph g;
    private final Metrics M;
    private int time = 0, sccCount = 0;
    private final int[] disc, low, comp;
    private final boolean[] inStack;
    private final Deque<Integer> st = new ArrayDeque<>();
    private final List<List<Integer>> components = new ArrayList<>();

    public TarjanSCC(Graph g, Metrics metrics) {
        this.g = g;
        this.M = metrics;
        disc = new int[g.n];
        Arrays.fill(disc, -1);
        low = new int[g.n];
        comp = new int[g.n];
        Arrays.fill(comp, -1);
        inStack = new boolean[g.n];
    }

    public List<List<Integer>> run() {
        long t0 = System.nanoTime();
        for (int u = 0; u < g.n; u++) {
            if (disc[u] == -1) dfs(u);
        }
        M.nsTime = System.nanoTime() - t0;
        return components;
    }

    private void dfs(int u) {
        M.dfsVisits++;
        disc[u] = low[u] = time++;
        st.push(u);
        inStack[u] = true;

        for (var e : g.adj.get(u)) {
            M.edgesSeen++;
            int v = e.v();
            if (disc[v] == -1) {
                dfs(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (inStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        // если нашли корень компоненты
        if (low[u] == disc[u]) {
            List<Integer> compList = new ArrayList<>();
            while (true) {
                int x = st.pop();
                inStack[x] = false;
                comp[x] = sccCount;
                compList.add(x);
                if (x == u) break;
            }
            components.add(compList);
            sccCount++;
        }
    }

    public int[] componentOf() { return comp; }
    public int componentsCount() { return sccCount; }
}
