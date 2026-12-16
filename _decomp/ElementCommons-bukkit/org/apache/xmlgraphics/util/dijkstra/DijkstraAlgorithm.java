// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.dijkstra;

import java.util.Iterator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Comparator;

public class DijkstraAlgorithm
{
    public static final int INFINITE = Integer.MAX_VALUE;
    private final Comparator penaltyComparator;
    private EdgeDirectory edgeDirectory;
    private TreeSet priorityQueue;
    private Set finishedVertices;
    private Map lowestPenalties;
    private Map predecessors;
    
    public DijkstraAlgorithm(final EdgeDirectory edgeDirectory) {
        this.penaltyComparator = new Comparator() {
            @Override
            public int compare(final Object left, final Object right) {
                final int leftPenalty = DijkstraAlgorithm.this.getLowestPenalty((Vertex)left);
                final int rightPenalty = DijkstraAlgorithm.this.getLowestPenalty((Vertex)right);
                if (leftPenalty < rightPenalty) {
                    return -1;
                }
                if (leftPenalty == rightPenalty) {
                    return ((Comparable)left).compareTo(right);
                }
                return 1;
            }
        };
        this.priorityQueue = new TreeSet(this.penaltyComparator);
        this.finishedVertices = new HashSet();
        this.lowestPenalties = new HashMap();
        this.predecessors = new HashMap();
        this.edgeDirectory = edgeDirectory;
    }
    
    protected int getPenalty(final Vertex start, final Vertex end) {
        return this.edgeDirectory.getPenalty(start, end);
    }
    
    protected Iterator getDestinations(final Vertex origin) {
        return this.edgeDirectory.getDestinations(origin);
    }
    
    private void reset() {
        this.finishedVertices.clear();
        this.priorityQueue.clear();
        this.lowestPenalties.clear();
        this.predecessors.clear();
    }
    
    public void execute(final Vertex start, final Vertex destination) {
        if (start == null || destination == null) {
            throw new NullPointerException("start and destination may not be null");
        }
        this.reset();
        this.setShortestDistance(start, 0);
        this.priorityQueue.add(start);
        while (this.priorityQueue.size() > 0) {
            final Vertex u = this.priorityQueue.first();
            this.priorityQueue.remove(u);
            if (destination.equals(u)) {
                break;
            }
            this.finishedVertices.add(u);
            this.relax(u);
        }
    }
    
    private void relax(final Vertex u) {
        final Iterator iter = this.getDestinations(u);
        while (iter.hasNext()) {
            final Vertex v = iter.next();
            if (this.isFinished(v)) {
                continue;
            }
            final int shortDist = this.getLowestPenalty(u) + this.getPenalty(u, v);
            if (shortDist >= this.getLowestPenalty(v)) {
                continue;
            }
            this.setShortestDistance(v, shortDist);
            this.setPredecessor(v, u);
        }
    }
    
    private void setPredecessor(final Vertex a, final Vertex b) {
        this.predecessors.put(a, b);
    }
    
    private boolean isFinished(final Vertex v) {
        return this.finishedVertices.contains(v);
    }
    
    private void setShortestDistance(final Vertex vertex, final int distance) {
        this.priorityQueue.remove(vertex);
        this.lowestPenalties.put(vertex, distance);
        this.priorityQueue.add(vertex);
    }
    
    public int getLowestPenalty(final Vertex vertex) {
        final Integer d = this.lowestPenalties.get(vertex);
        return (d == null) ? Integer.MAX_VALUE : d;
    }
    
    public Vertex getPredecessor(final Vertex vertex) {
        return this.predecessors.get(vertex);
    }
}
