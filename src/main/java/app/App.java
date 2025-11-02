package app;

import common.*;
import graph.scc.*;
import graph.topo.*;
import graph.dagsp.*;

import java.nio.file.*;
import java.util.*;
import com.google.gson.*;

public class App {
    static class Input {
        boolean directed;
        int n, source;
        String weight_model;
        EdgeJson[] edges;
        static class EdgeJson { int u,v,w; }
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: java -jar target/app.jar data/your.json");
            return;
        }

        String json = Files.readString(Path.of(args[0]));
        Input in = new Gson().fromJson(json, Input.class);

        Graph g = new Graph(in.n, in.directed);
        for (var e : in.edges) g.addEdge(e.u, e.v, e.w);

        Metrics m = new Metrics();
        TarjanSCC tarjan = new TarjanSCC(g, m);
        var sccs = tarjan.run();
        int[] comp = tarjan.componentOf();
        int C = tarjan.componentsCount();
        System.out.println("FILE=" + args[0]);
        System.out.println("V=" + g.n + ", E=" + Arrays.stream(g.adj.toArray(new List[0])).mapToInt(List::size).sum());
        System.out.println("#SCC=" + C + ", SCCs=" + sccs);

        Graph dag = CondensationGraph.build(g, comp, C);
        m.reset();
        var topo = TopologicalSort.kahn(dag, m);
        System.out.println("TopoOrder=" + topo + ", TopoLen=" + topo.size());

        int srcComp = comp[in.source];
        m.reset();
        var sp = DagShortestPaths.shortestOnDag(dag, topo, srcComp, m);
        System.out.println("ShortestDistFromComp" + srcComp + "=" + Arrays.toString(sp.dist) + ", relaxations=" + m.relaxations);

        m.reset();
        var inv = DagShortestPaths.longestOnDagByInversion(dag, topo, srcComp, m);
        int best = Integer.MIN_VALUE, tBest = -1;
        for (int i = 0; i < dag.n; i++) {
            if (inv.dist[i] != Integer.MAX_VALUE) {
                int len = -inv.dist[i];
                if (len > best) { best = len; tBest = i; }
            }
        }
        System.out.println("CriticalLen=" + best + ", CriticalPath(comp)=" + inv.pathTo(tBest));
    }
}
