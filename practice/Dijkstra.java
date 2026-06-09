package practice;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Dijkstra.java — Shortest Path Practice Problem
 *
 * Dijkstra's Algorithm finds the shortest path from a given source node
 * to every other node in a weighted, undirected graph with non-negative edge weights.
 *
 * The graph is represented as an adjacency list:
 *   - adjacencyList is an ArrayList where each index corresponds to a node.
 *   - Each entry at index i holds an ArrayList of int[] pairs: [neighborNode, edgeWeight].
 *
 * Example graph (4 nodes: A=0, B=1, C=2, D=3):
 *
 * A ----4---- B
 * |           |
 * |           |
 * 2           1
 * |           |
 * |           |
 * C ----3---- D
 *
 * Your task:
 *   Complete the dijkstra() method below.
 *   The addEdge() helper is already implemented for you.
 *
 * Hints:
 *   - Use a PriorityQueue (min-heap) ordered by distance to always process
 *     the closest unvisited node first.
 *   - Initialize all distances to Integer.MAX_VALUE, except the source (set to 0).
 *   - For each neighbor, check if the path through the current node is shorter
 *     than the currently known distance. If so, update and re-queue.
 *   - Use a stale-entry guard: if the popped distance is greater than the
 *     recorded shortest distance for that node, skip it.
 */
public class Dijkstra {

    /**
     * Finds the shortest distance from src to every other node in the graph.
     *
     * @param adj the graph as an adjacency list
     *                      each entry is a list of int[] pairs: [neighborNode, edgeWeight]
     * @param src    the index of the starting node
     * @return              an ArrayList where index i holds the shortest distance from
     *                      src to node i (Integer.MAX_VALUE if unreachable)
     */
    static ArrayList<Integer> dijkstra(ArrayList<ArrayList<int[]>> adj, int src) {

        int totalNodes = adj.size();

        // A min-heap that pulls the smallest value first
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // --- YOUR IMPLEMENTATION GOES HERE ---
        // Step 1: Create an int[] shortestDist array of size totalNodes.
        //         Fill it with Integer.MAX_VALUE to represent unknown distances.

        // Step 2: Set shortestDist[src] = 0 and offer {0, src} to the queue.

        // Step 3: While the queue is not empty:
        //           a. Poll the entry with the smallest distance.
        //           b. Unpack currentDist and currentNode from the entry.
        //           c. Stale-entry guard: if currentDist > shortestDist[currentNode], skip (continue).
        //           d. For each neighbor entry in adjacencyList.get(currentNode):
        //                - Unpack neighborNode and edgeWeight.
        //                - Compute distThroughCurrent = shortestDist[currentNode] + edgeWeight.
        //                - If distThroughCurrent < shortestDist[neighborNode]:
        //                    * Update shortestDist[neighborNode].
        //                    * Offer {distThroughCurrent, neighborNode} to the queue.

        // Step 4: Convert shortestDist to an ArrayList<Integer> and return it.

        return new ArrayList<>();
    }

    /**
     * Adds an undirected edge between nodes u and v with the given weight.
     * Because the graph is undirected, the edge is added in both directions.
     *
     * @param adjacencyList the graph to add the edge to
     * @param u             index of the first node
     * @param v             index of the second node
     * @param weight        the weight of the edge
     */
    static void addEdge(ArrayList<ArrayList<int[]>> adjacencyList, int u, int v, int weight) {
        adjacencyList.get(u).add(new int[]{v, weight});
        adjacencyList.get(v).add(new int[]{u, weight});
    }
}