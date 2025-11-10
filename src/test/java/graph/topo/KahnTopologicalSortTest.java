import main.java.graph.topo.KahnTopologicalSort;
import main.java.graph.util.Graph;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class KahnTopologicalSortTest {

    @Test
    public void testSimpleTopoOrder() {
        Graph g = new Graph(6, true);
        g.addEdge(5, 2);
        g.addEdge(5, 0);
        g.addEdge(4, 0);
        g.addEdge(4, 1);
        g.addEdge(2, 3);
        g.addEdge(3, 1);

        KahnTopologicalSort topo = new KahnTopologicalSort(g);
        List<Integer> order = KahnTopologicalSort.sort();

        // Топологический порядок должен включать все вершины
        assertEquals(6, order.size());
        // Проверяем, что зависимости соблюдены
        assertTrue(order.indexOf(5) < order.indexOf(2));
        assertTrue(order.indexOf(2) < order.indexOf(3));
        assertTrue(order.indexOf(3) < order.indexOf(1));
    }
}