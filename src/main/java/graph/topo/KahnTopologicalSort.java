package main.java.graph.topo;

import main.java.graph.util.Graph;
import main.java.graph.util.Metrics;

import java.util.*;

public class KahnTopologicalSort {
    public KahnTopologicalSort(Graph g) {
    }

    public static List<Integer> sort() {
        Graph g = null;
        int n = g.size();
        int[] indeg = new int[n];

        for (int u = 0; u < n; u++)
            for (Graph.Edge e : g.getNeighbors(u))
                indeg[e.to]++;

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++)
            if (indeg[i] == 0) q.add(i);

        List<Integer> order = new ArrayList<>();
        Metrics m = new Metrics();
        m.start();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (Graph.Edge e : g.getNeighbors(u)) {
                indeg[e.to]--;
                m.increment();
                if (indeg[e.to] == 0) q.add(e.to);
            }
        }
        m.stop();
        return order;
    }
}