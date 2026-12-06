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
    @Test
    public void testAddEdge() {
        Graph graph = new Graph();

        graph.addVertex(1);
        graph.addVertex(2);
        graph.addEdge(1, 2);

        assertTrue(graph.hasEdge(1, 2));
        assertTrue(graph.hasEdge(2, 1));
    }
    @Test
    public void testRemoveVertex() {
        Graph graph = new Graph();

        graph.addVertex(1);
        graph.addVertex(2);
        graph.addEdge(1, 2);

        graph.removeVertex(1);

        assertFalse(graph.hasVertex(1));
        assertFalse(graph.hasEdge(2, 1));
    }
    @Test
    public void testHasEdge() {
        Graph graph = new Graph();

        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);

        graph.addEdge(1, 2);

        assertTrue(graph.hasEdge(1, 2));
        assertFalse(graph.hasEdge(1, 3));
    }
    @Test
    public void testAddDuplicateVertex() {
        Graph graph = new Graph();

        graph.addVertex(1);
        graph.addVertex(1);

        assertTrue(graph.hasVertex(1));
    }
    @Test
    public void testAddEdgeWithoutVertex() {
        Graph graph = new Graph();

        graph.addVertex(1);
        graph.addEdge(1, 2);

        assertFalse(graph.hasEdge(1, 2));
    }
}
