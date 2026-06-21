import java.util.*;

public class ResourceAllocationGraph {

    private Map<String, List<String>> graph = new HashMap<>();

    public void addNode(String node) {
        graph.putIfAbsent(node, new ArrayList<>());
    }

    public void addEdge(String from, String to) {
        addNode(from);
        addNode(to);
        graph.get(from).add(to);
    }

    public Set<String> getNodes() {
        return graph.keySet();
    }

    public Map<String, List<String>> getGraph() {
        return graph;
    }

    public boolean hasDeadlock() {
        return !getDeadlockCycle().isEmpty();
    }

    public Set<String> getDeadlockCycle() {

        Set<String> cycleEdges = new HashSet<>();

        Set<String> visited = new HashSet<>();
        Set<String> stack = new HashSet<>();

        for(String node : graph.keySet()) {

            if(dfs(node, visited, stack, cycleEdges))
                return cycleEdges;
        }

        return cycleEdges;
    }

    private boolean dfs(String node,
                        Set<String> visited,
                        Set<String> stack,
                        Set<String> cycleEdges) {

        if(stack.contains(node))
            return true;

        if(visited.contains(node))
            return false;

        visited.add(node);
        stack.add(node);

        for(String next : graph.get(node)) {

            if(stack.contains(next)) {
                cycleEdges.add(node + "->" + next);
                return true;
            }

            if(dfs(next, visited, stack, cycleEdges)) {
                cycleEdges.add(node + "->" + next);
                return true;
            }
        }

        stack.remove(node);
        return false;
    }

    public boolean isDeadlockEdge(String from, String to) {
        return getDeadlockCycle().contains(from + "->" + to);
    }
}