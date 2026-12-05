package topic_12_graph;

import java.util.ArrayList;

public class IsCycleDirected {
  static class Edge {
    int src;
    int dest;

    public Edge(int s, int d) {
      this.src = s;
      this.dest = d;
    }
  }

  public static void createGraph(ArrayList<Edge> graph[]) {
    for (int i = 0; i < graph.length; i++) {
      graph[i] = new ArrayList<>();
    }

    graph[0].add(new Edge(0, 2));

    graph[1].add(new Edge(1, 0));

    graph[2].add(new Edge(2, 3));

    graph[3].add(new Edge(3, 0));
  }

  // Time Complexity - O(V + E)
  public static boolean isCycleDirected(ArrayList<Edge> graph[], boolean visited[], int curr, boolean recStack[]) {
    recStack[curr] = true;
    visited[curr] = true;

    for (int i = 0; i < graph[curr].size(); i++) {
      Edge e = graph[curr].get(i);
      if (recStack[e.dest]) { // cycle
        return true;
      } else if (!visited[e.dest]) {
        if (isCycleDirected(graph, visited, e.dest, recStack)) {
          return true;
        }
      }
    }

    recStack[curr] = false;
    return false;
  }

  public static void main(String[] args) {

    int V = 4;
    ArrayList<Edge> graph[] = new ArrayList[V];

    createGraph(graph);

    System.out.println(isCycleDirected(graph, new boolean[V], 0, new boolean[V])); // true
  }
}
