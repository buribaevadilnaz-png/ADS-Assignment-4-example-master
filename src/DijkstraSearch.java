import java.util.*;

public class DijkstraSearch<T> extends Search<T> {
    private final Set<T> unsettledNodes;
    private final Map<T, Double> distances;
    private final WeightedGraph<T> graph;

    public DijkstraSearch(WeightedGraph<T> graph, T source) {
        super(source);
        unsettledNodes = new HashSet<>();
        distances = new HashMap<>();
        this.graph = graph;

        dijkstra();
    }

    public void dijkstra() {
        distances.put(source, 0D);
        unsettledNodes.add(source);

        while (unsettledNodes.size() > 0) {
            T current = getVertexWithMinimumWeight(unsettledNodes);

            unsettledNodes.remove(current);
            marked.add(current);

            List<T> adjacentNeighbors = graph.adjacencyList(current);
            for (T nextNode : adjacentNeighbors) {
                double currentDist = getShortestDistance(current);
                double edgeWeight = getDistance(current, nextNode);
                double calculatedDist = currentDist + edgeWeight;

                if (calculatedDist < getShortestDistance(nextNode)) {
                    distances.put(nextNode, calculatedDist);
                    edgeTo.put(nextNode, current); // inverted adding
                    unsettledNodes.add(nextNode);
                }
            }
        }
    }

    private double getDistance(T node, T target) {
        Map<Vertex<T>, Double> m = graph.getAdjacentVertices(node);
        for (Vertex<T> vertex : m.keySet()){
            if (vertex.getData().equals(target)) {
                return m.get(vertex);
            }
        }

//        for (Edge<T> edge : graph.getEdges(node)) {
//            if (edge.getDest().equals(target))
//                return edge.getWeight();
//        }

        throw new RuntimeException("Not found!");
    }

    private T getVertexWithMinimumWeight(Set<T> vertices) {
        T minimum = null;
        for (T vertex : vertices) {
            if (minimum == null) {
                minimum = vertex;

                continue;
            }

            if (getShortestDistance(vertex) < getShortestDistance(minimum))
                minimum = vertex;
        }

        return minimum;
    }

    private double getShortestDistance(T destination) {
        Double d = distances.get(destination);

        return (d == null ? Double.MAX_VALUE : d);
    }
}