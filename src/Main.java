import java.util.*;

public class Main {
    private Map<Integer, List<Integer>> adj = new HashMap<Integer, List<Integer>>();

    public static void main(String[] args) {
        Main graph = new Main();

        int start = 1;
        int target = 7;

        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 5);
        graph.addEdge(2, 6);
        graph.addEdge(4, 7);
        graph.addEdge(6, 8);

        System.out.println();
        graph.dfs(start, target);
        System.out.println();
        graph.bfs(start, target);

    }

    public void addEdge(int u, int v) {
        if (!adj.containsKey(u))
            adj.put(u, new ArrayList<Integer>());
        if (!adj.containsKey(v))
            adj.put(v, new ArrayList<Integer>());
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    private boolean bfsRec(int current, int target, Set<Integer> visited) {
        visited.add(current);
        System.out.println("Visited: " + current);

        if (current == target) {
            System.out.println("Found: " + target);
            return true;
        }
        List<Integer> neighbours = adj.containsKey(current) ? adj.get(current) : new ArrayList<>();
        Collections.sort(neighbours);

        for (int next : neighbours) {
            if (!visited.contains(next)) {
                boolean found = bfsRec(next, target, visited);
                if (found) {
                    return true;
                }
            }
        }
        return false;
    }

    private void dfs(int start, int target) {
        Set<Integer> visited = new HashSet<>();
        System.out.println("DFS:");
        boolean found = bfsRec(start, target, visited);

        if (!found) {
            System.out.println("Target not found!");
        }
    }

    private void bfs(int start, int target) {
        System.out.println("BFS:");
        Set<Integer> visited = new HashSet<>();
        LinkedList<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Visited: " + current);
            if (current == target) {
                System.out.println("Found: " + target);
                return;
            }

            List<Integer> neighbours = adj.containsKey(current) ? adj.get(current) : new ArrayList<>();
            Collections.sort(neighbours);

            for (int next : neighbours) {
                if (!visited.contains(next)) {
                    visited.add(next);
                    queue.add(next);
                }
            }
        }
    }

}
