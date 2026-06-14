package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Dijkstra.java — Shortest Path Practice Problem
 *
 * Dijkstra's Algorithm finds the shortest path from a given source node
 * to every other node in a weighted, undirected graph with non-negative edge
 * weights.
 *
 * The graph is represented as an adjacency list:
 * - adjacencyList is an ArrayList where each index corresponds to a node.
 * - Each entry at index i holds an ArrayList of int[] pairs: [neighborNode,
 * edgeWeight].
 *
 * Example graph (4 nodes: A=0, B=1, C=2, D=3):
 *
 * A ----4---- B
 * | |
 * | |
 * 2 1
 * | |
 * | |
 * C ----3---- D
 *
 * Your task:
 * Complete the dijkstra() method below.
 * The addEdge() helper is already implemented for you.
 *
 * Hints:
 * - Use a PriorityQueue (min-heap) ordered by distance to always process
 * the closest unvisited node first.
 * - Initialize all distances to Integer.MAX_VALUE, except the source (set to
 * 0).
 * - For each neighbor, check if the path through the current node is shorter
 * than the currently known distance. If so, update and re-queue.
 * - Use a stale-entry guard: if the popped distance is greater than the
 * recorded shortest distance for that node, skip it.
 */
public class Dijkstra {

    /**
     * Finds the shortest distance from src to every other node in the graph.
     *
     * @param adj the graph as an adjacency list
     *            each entry is a list of int[] pairs: [neighborNode, edgeWeight]
     * @param src the index of the starting node
     * @return an ArrayList where index i holds the shortest distance from
     *         src to node i (Integer.MAX_VALUE if unreachable)
     */
    static ArrayList<Integer> dijkstra(ArrayList<ArrayList<int[]>> adj, int src) {

        int totalNodes = adj.size();

        // A min heap that pulls the smallest value first
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // Step 1: fill every distance with infinity
        int[] shortestDist = new int[totalNodes];
        Arrays.fill(shortestDist, Integer.MAX_VALUE);

        // Step 2: source node costs 0 to reach itself
        shortestDist[src] = 0;
        minHeap.offer(new int[] { 0, src });

        // Step 3: process nodes until the queue is empty
        while (!minHeap.isEmpty()) {

            int[] current = minHeap.poll();
            int currentDist = current[0];
            int currentNode = current[1];

            // skip if we already found a shorter path to this node
            if (currentDist > shortestDist[currentNode])
                continue;

            // check each neighbor of the current node
            for (int[] neighbor : adj.get(currentNode)) {
                int neighborNode = neighbor[0];
                int edgeWeight = neighbor[1];

                int distThroughCurrent = shortestDist[currentNode] + edgeWeight;

                // if this path is shorter, update and add to queue
                if (distThroughCurrent < shortestDist[neighborNode]) {
                    shortestDist[neighborNode] = distThroughCurrent;
                    minHeap.offer(new int[] { distThroughCurrent, neighborNode });
                }
            }
        }

        // Step 4: convert int[] to ArrayList and return
        ArrayList<Integer> result = new ArrayList<>();
        for (int dist : shortestDist) {
            result.add(dist);
        }
        return result;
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
        adjacencyList.get(u).add(new int[] { v, weight });
        adjacencyList.get(v).add(new int[] { u, weight });
    }
}