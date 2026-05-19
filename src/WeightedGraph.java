import java.util.*;

public class WeightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> map = new HashMap<>();
//    private final Map<T, List<Edge<T>>> map = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(T v) {
        if (!hasVertex(v)) {
            map.put(v, new Vertex<>(v));
        }
//        map.put(v, new LinkedList<>());
    }

    public void addEdge(T source, T dest, double weight) {
        if (!hasVertex(source)) addVertex(source);
        if (!hasVertex(dest)) addVertex(dest);

        if (source.equals(dest) || hasEdge(source, dest)) {
            return; // reject parallels & self-loops
        }

        Vertex<T> srcVertex = map.get(source);
        srcVertex.addAdjacentVertex(new Vertex<>(dest), weight);
//        map.get(source).add(new Edge<>(source, dest, weight));

        if (undirected) {
            Vertex<T> destVertex = map.get(dest);
            destVertex.addAdjacentVertex(new Vertex<>(source), weight);
        }
//            map.get(dest).add(new Edge<>(dest, source, weight));
    }

    public int getVerticesCount() {
        return map.size();
    }

    public int getEdgesCount() {
        int totalEdges = 0;
        for (Vertex<T> currentVertex : map.values()) {
            totalEdges += currentVertex.size();
        }

        return undirected ? (totalEdges / 2) : totalEdges;
    }

    public boolean hasVertex(T v) {
        return map.containsKey(v);
    }

    public boolean hasEdge(T source, T dest) {
        if (hasVertex(source)) {
            return map.get(source).contains(dest);
        }
        return false;
//        return map.get(source).contains(new Edge<>(source, dest));
    }

    public List<T> adjacencyList(T v) {
        List<T> neighbors = new LinkedList<>();
        Map<Vertex<T>, Double> adjacentMap = map.get(v).getAdjacentVertices();

        for (Vertex<T> adj : adjacentMap.keySet()){
            neighbors.add(adj.getData());
        }

        return neighbors;

//        List<T> vertices = new LinkedList<>();
//        for (Edge<T> e : map.get(v)) {
//            vertices.add(e.getDest());
//        }
//
//        return vertices;
    }

    public Map<Vertex<T>, Double> getAdjacentVertices(T v){
        return map.get(v).getAdjacentVertices();
    }
//    public Iterable<Edge<T>> getEdges(T v) {
//        if (!hasVertex(v)) return null;
//
//        return map.get(v);
//    }
}