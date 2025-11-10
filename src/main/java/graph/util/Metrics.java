package main.java.graph.util;

public class Metrics {
    private long start;
    private long end;
    private int counter = 0;

    public void start() {
        start = System.nanoTime();
    }

    public void stop() {
        end = System.nanoTime();
    }

    public void increment() {
        counter++;
    }

    public int getCount() {
        return counter;
    }

    public long getTimeMs() {
        return (end - start) / 1_000_000;
    }

    @Override
    public String toString() {
        return "Ops=" + counter + ", Time=" + getTimeMs() + "ms";
    }
}
