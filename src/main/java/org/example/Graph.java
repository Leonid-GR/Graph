package org.example;


import java.util.HashMap;
import java.util.HashSet;

public class Graph {

    private HashMap<Integer, HashSet<Integer>> graph;

    public Graph() {
        graph = new HashMap<>();
    }


    public void addVertex(int vertex) {
        graph.putIfAbsent(vertex, new HashSet<>());
    }

    public void addEdge(int source, int destination) {
        if (hasVertex(source) && hasVertex(destination)) {
            graph.get(source).add(destination);
            graph.get(destination).add(source);
        }
    }

    public void removeVertex(int vertex) {
        graph.remove(vertex);

        for (int key : graph.keySet()) {
            graph.get(key).remove(vertex);
        }
    }

    public void removeEdge(int source, int destination) {
        if (hasVertex(source) && hasVertex(destination)) {
            graph.get(source).remove(destination);
            graph.get(destination).remove(source);
        }
    }

    public boolean hasVertex(int vertex) {
        return graph.containsKey(vertex);
    }

    public boolean hasEdge(int source, int destination) {
        if (hasVertex(source) && hasVertex(destination)) {
            return graph.get(source).contains(destination);
        }

        return false;
    }

    public void printGraph() {
        for (int vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
