package topic_12_graph;

import java.util.ArrayList;

public class AllPathsFromSrcToTarget {
  static class Edge {
    int src;
    int dest;
    int weight;

    Edge(int src, int dest, int wt) {
      this.src = src;
      this.dest = dest;
      this.weight = wt;
    }
  }

  public static void createGraph(ArrayList<Edge> graph[]) {
    for (int i = 0; i < graph.length; i++) {
      graph[i] = new ArrayList<>();
    }

    graph[0].add(new Edge(0, 1, 2));
    graph[0].add(new Edge(0, 2, 4));

    graph[1].add(new Edge(1, 0, 2));
    graph[1].add(new Edge(1, 2, 1));
    graph[1].add(new Edge(1, 3, 7));

    graph[2].add(new Edge(2, 0, 4));
    graph[2].add(new Edge(2, 1, 1));
    graph[2].add(new Edge(2, 4, 3));

    graph[3].add(new Edge(3, 1, 7));
    graph[3].add(new Edge(3, 4, 2));
    graph[3].add(new Edge(3, 5, 1));

    graph[4].add(new Edge(4, 2, 3));
    graph[4].add(new Edge(4, 3, 2));
    graph[4].add(new Edge(4, 5, 5));

    graph[5].add(new Edge(5, 3, 1));
    graph[5].add(new Edge(5, 4, 5));
  }

  // using modified dfs
  // Time Complexity - O(V^V)
  public static void printAllPaths(ArrayList<Edge> graph[], boolean visited[], int curr, String path, int target) {
    if (curr == target) {
      System.out.println(path);
      return;
    }

    for (int i = 0; i < graph[curr].size(); i++) {
      Edge e = graph[curr].get(i);
      if (!visited[e.dest]) {
        visited[curr] = true;
        printAllPaths(graph, visited, e.dest, path + e.dest, target);
        visited[curr] = false;
      }
    }
  }

  public static void main(String[] args) {
    int V = 6;

    ArrayList<Edge> graph[] = new ArrayList[V];

    createGraph(graph);

    int src = 0;
    int tar = 5;

    // expected output
    // 012435
    // 01245
    // 01345
    // 0135
    // 021345
    // 02135
    // 02435
    // 0245
    printAllPaths(graph, new boolean[V], src, "0", tar);

  }

}
