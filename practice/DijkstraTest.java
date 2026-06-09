package practice;
import java.util.ArrayList;

/**
 * DijkstraTest.java — Test Suite for Dijkstra.java
 *
 * Run this file to verify your dijkstra() implementation is correct.
 * Each test case prints PASS or FAIL along with details on what went wrong.
 */
public class DijkstraTest {

    static int passed = 0;
    static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Running Dijkstra Tests ===\n");

        testBasicSixNodeGraph();
        testSingleNode();
        testTwoNodes();
        testLinearChain();
        testUnreachableNode();
        testAlternateShorterPath();

        System.out.println("\n=== Results: " + passed + " passed, " + failed + " failed ===");
    }

    // -------------------------------------------------------------------------
    // Test 1: The A-F graph from the practice problem
    //
    //   Nodes: A=0, B=1, C=2, D=3, E=4, F=5
    //   Edges: A-C(5), A-B(3), C-B(1), C-D(4), B-E(6), D-E(3), D-F(4), E-F(2)
    //   Source: A (index 0)
    //   Expected shortest distances from A:
    //     A=0, B=3, C=4, D=8, E=9, F=11
    // -------------------------------------------------------------------------
    static void testBasicSixNodeGraph() {
        ArrayList<ArrayList<int[]>> graph = buildGraph(6);
        Dijkstra.addEdge(graph, 0, 2, 5); // A - C
        Dijkstra.addEdge(graph, 0, 1, 3); // A - B
        Dijkstra.addEdge(graph, 2, 1, 1); // C - B
        Dijkstra.addEdge(graph, 2, 3, 4); // C - D
        Dijkstra.addEdge(graph, 1, 4, 6); // B - E
        Dijkstra.addEdge(graph, 3, 4, 3); // D - E
        Dijkstra.addEdge(graph, 3, 5, 4); // D - F
        Dijkstra.addEdge(graph, 4, 5, 2); // E - F

        ArrayList<Integer> result = Dijkstra.dijkstra(graph, 0);
        int[] expected = {0, 3, 4, 8, 9, 11};
        check("Test 1 - Six-node A-F graph (source = A)", result, expected);
    }

    // -------------------------------------------------------------------------
    // Test 2: Single node graph
    //   Only one node, no edges. Source is itself.
    //   Expected: [0]
    // -------------------------------------------------------------------------
    static void testSingleNode() {
        ArrayList<ArrayList<int[]>> graph = buildGraph(1);
        ArrayList<Integer> result = Dijkstra.dijkstra(graph, 0);
        int[] expected = {0};
        check("Test 2 - Single node graph", result, expected);
    }

    // -------------------------------------------------------------------------
    // Test 3: Two nodes connected by one edge
    //   0 ---7--- 1
    //   Source: 0
    //   Expected: [0, 7]
    // -------------------------------------------------------------------------
    static void testTwoNodes() {
        ArrayList<ArrayList<int[]>> graph = buildGraph(2);
        Dijkstra.addEdge(graph, 0, 1, 7);
        ArrayList<Integer> result = Dijkstra.dijkstra(graph, 0);
        int[] expected = {0, 7};
        check("Test 3 - Two nodes, one edge (weight 7)", result, expected);
    }

    // -------------------------------------------------------------------------
    // Test 4: Linear chain of 5 nodes
    //   0 --2-- 1 --3-- 2 --1-- 3 --4-- 4
    //   Source: 0
    //   Expected: [0, 2, 5, 6, 10]
    // -------------------------------------------------------------------------
    static void testLinearChain() {
        ArrayList<ArrayList<int[]>> graph = buildGraph(5);
        Dijkstra.addEdge(graph, 0, 1, 2);
        Dijkstra.addEdge(graph, 1, 2, 3);
        Dijkstra.addEdge(graph, 2, 3, 1);
        Dijkstra.addEdge(graph, 3, 4, 4);
        ArrayList<Integer> result = Dijkstra.dijkstra(graph, 0);
        int[] expected = {0, 2, 5, 6, 10};
        check("Test 4 - Linear chain: 0-1-2-3-4", result, expected);
    }

    // -------------------------------------------------------------------------
    // Test 5: Graph with an unreachable node
    //   Nodes 0,1,2 are connected. Node 3 is isolated (no edges).
    //   Source: 0
    //   Expected: [0, 1, 4, Integer.MAX_VALUE]
    // -------------------------------------------------------------------------
    static void testUnreachableNode() {
        ArrayList<ArrayList<int[]>> graph = buildGraph(4);
        Dijkstra.addEdge(graph, 0, 1, 1);
        Dijkstra.addEdge(graph, 1, 2, 3);
        // Node 3 intentionally left disconnected
        ArrayList<Integer> result = Dijkstra.dijkstra(graph, 0);
        int[] expected = {0, 1, 4, Integer.MAX_VALUE};
        check("Test 5 - Unreachable node (node 3 isolated)", result, expected);
    }

    // -------------------------------------------------------------------------
    // Test 6: Graph where the algorithm must choose a longer-hop shorter-cost path
    //   Direct path 0->2 costs 10, but path 0->1->2 costs 1+2=3.
    //   Verifies relaxation is working correctly.
    //   Source: 0
    //   Expected: [0, 1, 3, 8]
    // -------------------------------------------------------------------------
    static void testAlternateShorterPath() {
        ArrayList<ArrayList<int[]>> graph = buildGraph(4);
        Dijkstra.addEdge(graph, 0, 2, 10); // direct but expensive
        Dijkstra.addEdge(graph, 0, 1, 1);  // cheap first hop
        Dijkstra.addEdge(graph, 1, 2, 2);  // cheap second hop (total: 3)
        Dijkstra.addEdge(graph, 2, 3, 5);
        ArrayList<Integer> result = Dijkstra.dijkstra(graph, 0);
        int[] expected = {0, 1, 3, 8};
        check("Test 6 - Relaxation: indirect path 0->1->2 cheaper than direct 0->2", result, expected);
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    /** Creates an adjacency list for a graph with the given number of nodes. */
    static ArrayList<ArrayList<int[]>> buildGraph(int nodeCount) {
        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < nodeCount; i++)
            graph.add(new ArrayList<>());
        return graph;
    }

    /** Compares the result against expected values and prints PASS or FAIL. */
    static void check(String testName, ArrayList<Integer> result, int[] expected) {
        if (result == null) {
            System.out.println("FAIL  " + testName);
            System.out.println("      Your method returned null.\n");
            failed++;
            return;
        }
        if (result.size() != expected.length) {
            System.out.println("FAIL  " + testName);
            System.out.println("      Expected size " + expected.length
                    + " but got size " + result.size() + ".\n");
            failed++;
            return;
        }
        boolean allCorrect = true;
        StringBuilder details = new StringBuilder();
        for (int i = 0; i < expected.length; i++) {
            int got = result.get(i);
            if (got != expected[i]) {
                allCorrect = false;
                details.append("      Node ").append(i)
                       .append(": expected ").append(expected[i] == Integer.MAX_VALUE ? "MAX_VALUE" : expected[i])
                       .append(", got ").append(got == Integer.MAX_VALUE ? "MAX_VALUE" : got)
                       .append("\n");
            }
        }
        if (allCorrect) {
            System.out.println("PASS  " + testName);
            passed++;
        } else {
            System.out.println("FAIL  " + testName);
            System.out.print(details);
            failed++;
        }
        System.out.println();
    }
} 
