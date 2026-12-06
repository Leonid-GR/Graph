package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GraphTest {

    @Test
    public void testAddVertex() {
        Graph graph = new Graph();

        graph.addVertex(1);

        assertTrue(graph.hasVertex(1));
    }

}
