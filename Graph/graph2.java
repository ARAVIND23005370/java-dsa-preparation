package Graph;
//
//public class graph2 {
//
//    static void main() {
//        int n=5;
//        int[][] graph = new int[n][n];
//        addedge(graph,3,2);
//        addedge(graph,0,2);
//        addedge(graph,3,1);
//        addedge(graph,2,2);
//        addedge(graph,1,0);
//        addedge(graph,3,4);
//        printgraph(graph);
//    }
//    static void addedge(int[][] graph, int u, int v)
//    {
//            graph[u][v]=1;
//            graph[v][u]=1;
//    }
//    static void printgraph(int[][] graph)
//    {
//        for(int i=0;i< graph.length;i++)
//        {
//            for(int j=0;j< graph.length;j++)
//            {
//                System.out.print(graph[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//}

import java.util.*;

public class graph2 {

    public static void main(String[] args) {

        int n = 6; // A,B,C,D,E
        int[][] graph = new int[n][n];

        addedge(graph, 'A', 'B');
        addedge(graph, 'A', 'C');
        addedge(graph, 'C', 'D');
        addedge(graph, 'D', 'E');

        printgraph(graph);
    }

    static void addedge(int[][] graph, char a, char b) {
        int u = a - 'A';
        int v = b - 'A';

        graph[u][v] = 1;
        graph[v][u] = 1;
    }

    static void printgraph(int[][] graph) {
        for(int i=0;i<graph.length;i++) {
            for(int j=0;j<graph.length;j++) {
                System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }
    }
}