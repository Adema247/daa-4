package main.java.graph.util;

import java.util.*;

public class Graph {
    private final int n;
    private final boolean directed;
    private final List<List<Edge>> adj;

    public void addEdge(int i, int i1) {
    }

    public static class Edge {
        public final int from, to, weight;
        public Edge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    public Graph(int n, boolean directed) {
        this.n = n;
        this.directed = directed;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    }

    public void addEdge(int from, int to, int weight) {
        adj.get(from).add(new Edge(from, to, weight));
        if (!directed) adj.get(to).add(new Edge(to, from, weight));
    }

    public int size() {
        return n;
    }

    public List<Edge> getNeighbors(int v) {
        return adj.get(v);
    }

    public List<List<Edge>> getAdjacency() {
        return adj;
    }

    public boolean isDirected() {
        return directed;
    }
}
