package main.java.graph.dagsp;

import main.java.graph.util.Graph;
import main.java.graph.util.Metrics;
import java.util.*;

public class DagLongestPath {
    private final Graph g;
    private final int n;

    public DagLongestPath(Graph g) {
        this.g = g;
        this.n = g.size();
    }

    public int[] longest(int src, List<Integer> topo, Metrics m) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MIN_VALUE);
        dist[src] = 0;
        m.start();

        for (int u : topo) {
            if (dist[u] != Integer.MIN_VALUE) {
                for (Graph.Edge e : g.getNeighbors(u)) {
                    if (dist[e.to] < dist[u] + e.weight) {
                        dist[e.to] = dist[u] + e.weight;
                        m.increment();
                    }
                }
            }
        }

        m.stop();
        return dist;
    }
}