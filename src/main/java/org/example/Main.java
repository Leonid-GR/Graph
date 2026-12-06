package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    public static void main(String[] args) {

        Graph graph = new Graph();


        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);

        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);

        System.out.println("Початковий граф:");
        graph.printGraph();

        System.out.println("\nЧи існує вершина 2: " +
                graph.hasVertex(2));

        System.out.println("Чи існує ребро 1-2: " +
                graph.hasEdge(1, 2));

        graph.removeEdge(1, 2);

        System.out.println("\nПісля видалення ребра 1-2:");
        graph.printGraph();

        graph.removeVertex(3);

        System.out.println("\nПісля видалення вершини 3:");
        graph.printGraph();

        System.out.println("\nЧи існує вершина 3: " +
                graph.hasVertex(3));

        System.out.println("Чи існує ребро 1-2: " +
                graph.hasEdge(1, 2));
    }
}

