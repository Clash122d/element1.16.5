// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph.entities;

import java.util.Objects;
import java.util.List;

public final class Path
{
    private final List<Node> nodes;
    private final List<Edge> edges;
    
    public Path(final List<Node> nodes, final List<Edge> edges) {
        this.nodes = nodes;
        this.edges = edges;
    }
    
    public List<Node> getNodes() {
        return this.nodes;
    }
    
    public List<Edge> getEdges() {
        return this.edges;
    }
    
    public int length() {
        return this.edges.size();
    }
    
    public int nodeCount() {
        return this.nodes.size();
    }
    
    public Node firstNode() {
        return this.nodes.get(0);
    }
    
    public Node lastNode() {
        return this.nodes.get(this.nodes.size() - 1);
    }
    
    public Node getNode(final int index) {
        return this.nodes.get(index);
    }
    
    public Edge getEdge(final int index) {
        return this.edges.get(index);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Path path = (Path)o;
        return Objects.equals(this.nodes, path.nodes) && Objects.equals(this.edges, path.edges);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.nodes, this.edges);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Path{");
        sb.append("nodes=").append(this.nodes);
        sb.append(", edges=").append(this.edges);
        sb.append('}');
        return sb.toString();
    }
}
