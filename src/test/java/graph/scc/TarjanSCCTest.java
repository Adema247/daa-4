import main.java.graph.scc.TarjanSCC;
import main.java.graph.util.Graph;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TarjanSCCTest {

    @Test
    public void testSimpleSCC() {
        Graph g = new Graph(5, true);
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 0); // цикл (0,1,2)
        g.addEdge(1, 3);
        g.addEdge(3, 4);

        TarjanSCC tarjan = new TarjanSCC(g);
        List<List<Integer>> sccs = tarjan.run();

        // Должно быть 3 компоненты: [0,1,2], [3], [4]
        assertEquals(3, sccs.size());
        assertTrue(sccs.stream().anyMatch(c -> c.containsAll(List.of(0,1,2))));
        assertTrue(sccs.stream().anyMatch(c -> c.equals(List.of(3))));
        assertTrue(sccs.stream().anyMatch(c -> c.equals(List.of(4))));
    }
}