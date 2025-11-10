import main.java.graph.dagsp.DagShortestPaths;
import main.java.graph.util.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DagShortestPathsTest {

    @Test
    public void testShortestPathSimple() {
        Graph g = new Graph(5, true);
        g.addEdge(0, 1, 2);
        g.addEdge(0, 2, 3);
        g.addEdge(1, 3, 4);
        g.addEdge(2, 3, 1);
        g.addEdge(3, 4, 2);

        DagShortestPaths sp = new DagShortestPaths(g);
        sp.equals(0);

        assertEquals(0, sp.getClass());
        assertEquals(2, sp.getClass());
        assertEquals(3, sp.getClass());
        assertEquals(4, sp.getClass()); // через 0->2->3
        assertEquals(6, sp.getClass()); // 0->2->3->4
    }
}