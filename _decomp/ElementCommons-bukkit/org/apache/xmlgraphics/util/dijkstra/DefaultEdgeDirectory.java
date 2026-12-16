// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.dijkstra;

import java.util.Collections;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

public class DefaultEdgeDirectory implements EdgeDirectory
{
    private Map edges;
    
    public DefaultEdgeDirectory() {
        this.edges = new HashMap();
    }
    
    public void addEdge(final Edge edge) {
        Map directEdges = this.edges.get(edge.getStart());
        if (directEdges == null) {
            directEdges = new HashMap();
            this.edges.put(edge.getStart(), directEdges);
        }
        directEdges.put(edge.getEnd(), edge);
    }
    
    @Override
    public int getPenalty(final Vertex start, final Vertex end) {
        final Map edgeMap = this.edges.get(start);
        if (edgeMap != null) {
            final Edge route = edgeMap.get(end);
            if (route != null) {
                final int penalty = route.getPenalty();
                if (penalty < 0) {
                    throw new IllegalStateException("Penalty must not be negative");
                }
                return penalty;
            }
        }
        return 0;
    }
    
    @Override
    public Iterator getDestinations(final Vertex origin) {
        final Map directRoutes = this.edges.get(origin);
        if (directRoutes != null) {
            final Iterator iter = directRoutes.keySet().iterator();
            return iter;
        }
        return Collections.EMPTY_LIST.iterator();
    }
    
    public Iterator getEdges(final Vertex origin) {
        final Map directRoutes = this.edges.get(origin);
        if (directRoutes != null) {
            final Iterator iter = directRoutes.values().iterator();
            return iter;
        }
        return Collections.EMPTY_LIST.iterator();
    }
    
    public Edge getBestEdge(final Vertex start, final Vertex end) {
        Edge best = null;
        final Iterator iter = this.getEdges(start);
        while (iter.hasNext()) {
            final Edge edge = iter.next();
            if (edge.getEnd().equals(end) && (best == null || edge.getPenalty() < best.getPenalty())) {
                best = edge;
            }
        }
        return best;
    }
}
