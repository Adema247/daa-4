package main.java.graph.scc;

import main.java.graph.util.Graph;
import main.java.graph.util.Metrics;
import java.util.*;

public class TarjanSCC {
    private final Graph graph;
    private final int n;
    private int time = 0;
    private final int[] disc, low;
    private final boolean[] onStack;
    private final Stack<Integer> stack = new Stack<>();
    private final List<List<Integer>> components = new ArrayList<>();
    private final Metrics metrics;

    public TarjanSCC(Graph g, Metrics m) {
        this.graph = g;
        this.n = g.size();
        this.metrics = m;
        disc = new int[n];
        low = new int[n];
        onStack = new boolean[n];
        Arrays.fill(disc, -1);
    }

    public TarjanSCC(Graph g) {
        this(g, new Metrics());
    }

    public List<List<Integer>> run() {
        metrics.start();
        for (int i = 0; i < n; i++) {
            if (disc[i] == -1)
                dfs(i);
        }
        metrics.stop();
        return components;
    }

    private void dfs(int u) {
        disc[u] = low[u] = ++time;
        stack.push(u);
        onStack[u] = true;
        metrics.increment();

        for (Graph.Edge e : graph.getNeighbors(u)) {
            int v = e.to;
            if (disc[v] == -1) {
                dfs(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            List<Integer> comp = new ArrayList<>();
            int v;
            do {
                v = stack.pop();
                onStack[v] = false;
                comp.add(v);
            } while (v != u);
            components.add(comp);
        }
    }
}
