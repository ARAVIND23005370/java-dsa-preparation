package Graph;

//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class graph {
//
//    public static void main(String[] args)
//    {
//        Scanner sc = new Scanner(System.in);
//       int n=5;
//       int[][] graph = new int[n][n];
//        System.out.println("Enter the First two vertics");
//        for(int i=0;i<n;i++) {
//            int u=sc.nextInt();
//            int v=sc.nextInt();
//            if(u >= 0 && u < n && v >= 0 && v < n) {
//                AddEdge(graph, u, v);
//            } else {
//                System.out.println("Invalid vertex!");
//                i--;
//            }
//
//            System.out.println("Next Two vertics");
//        }
//       printGraph(graph);
//    }
//
//    static void AddEdge(int[][] graph , int u , int v){
//        graph[u][v]=1;
//        graph[v][u]=1;
//    }
//    static void printGraph(int[][] graph)
//    {
//        for(int i=0;i< graph.length;i++)
//        {
//            for(int j=0;j<graph.length;j++)
//            {
//                System.out.print(graph[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//}

import java.util.Scanner;

public class graph {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = 5;  // A, B, C, D, E
        int[][] graph = new int[n][n];

        System.out.print("Enter number of edges: ");
        int edges = sc.nextInt();

        for(int i = 0; i < edges; i++) {

            System.out.print("Enter two vertices (like A B): ");
            char uChar = sc.next().charAt(0);
            char vChar = sc.next().charAt(0);

            int u = uChar - 'A';
            int v = vChar - 'A';

            addEdge(graph, u, v);
        }

        printGraph(graph);
    }

    static void addEdge(int[][] graph, int u, int v) {
        graph[u][v] = 1;
        graph[v][u] = 1;
    }

    static void printGraph(int[][] graph) {
        for(int i = 0; i < graph.length; i++) {
            for(int j = 0; j < graph.length; j++) {
                System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }
    }
}