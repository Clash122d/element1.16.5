// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

public class PRTree<T>
{
    private MBRConverter<T> converter;
    private int branchFactor;
    private Node<T> root;
    private int numLeafs;
    private int height;
    
    public PRTree(final MBRConverter<T> converter, final int branchFactor) {
        this.converter = converter;
        this.branchFactor = branchFactor;
    }
    
    public void load(final Collection<? extends T> data) {
        if (this.root != null) {
            throw new IllegalStateException("Tree is already loaded");
        }
        this.numLeafs = data.size();
        final LeafBuilder lb = new LeafBuilder(this.converter.getDimensions(), this.branchFactor);
        final List<LeafNode<T>> leafNodes = new ArrayList<LeafNode<T>>(this.estimateSize(this.numLeafs));
        lb.buildLeafs(data, new DataComparators<Object>((MBRConverter<Object>)this.converter), new LeafNodeFactory(), leafNodes);
        this.height = 1;
        List<? extends Node<T>> nodes;
        List<InternalNode<T>> internalNodes;
        for (nodes = (List<? extends Node<T>>)leafNodes; nodes.size() > this.branchFactor; nodes = (List<? extends Node<T>>)internalNodes) {
            ++this.height;
            internalNodes = new ArrayList<InternalNode<T>>(this.estimateSize(nodes.size()));
            lb.buildLeafs(nodes, new InternalNodeComparators((MBRConverter<Object>)this.converter), new InternalNodeFactory(), internalNodes);
        }
        this.setRoot(nodes);
    }
    
    private int estimateSize(final int dataSize) {
        return (int)(1.0 / (this.branchFactor - 1) * dataSize);
    }
    
    private <N extends Node<T>> void setRoot(final List<N> nodes) {
        if (nodes.size() == 0) {
            this.root = (Node<T>)new InternalNode(new Object[0]);
        }
        else if (nodes.size() == 1) {
            this.root = nodes.get(0);
        }
        else {
            ++this.height;
            this.root = (Node<T>)new InternalNode(nodes.toArray());
        }
    }
    
    public MBR2D getMBR2D() {
        final MBR mbr = this.getMBR();
        if (mbr == null) {
            return null;
        }
        return new SimpleMBR2D(mbr.getMin(0), mbr.getMin(1), mbr.getMax(0), mbr.getMax(1));
    }
    
    public MBR getMBR() {
        return this.root.getMBR(this.converter);
    }
    
    public int getNumberOfLeaves() {
        return this.numLeafs;
    }
    
    public boolean isEmpty() {
        return this.numLeafs == 0;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public void find(final double xmin, final double ymin, final double xmax, final double ymax, final List<T> resultNodes) {
        this.find(new SimpleMBR(new double[] { xmin, xmax, ymin, ymax }), resultNodes);
    }
    
    public void find(final MBR query, final List<T> resultNodes) {
        this.validateRect(query);
        this.root.find(query, this.converter, resultNodes);
    }
    
    public Iterable<T> find(final double xmin, final double ymin, final double xmax, final double ymax) {
        return this.find(new SimpleMBR(new double[] { xmin, xmax, ymin, ymax }));
    }
    
    public Iterable<T> find(final MBR query) {
        this.validateRect(query);
        return new Iterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return new Finder(query);
            }
        };
    }
    
    private void validateRect(final MBR query) {
        for (int i = 0; i < this.converter.getDimensions(); ++i) {
            final double max = query.getMax(i);
            final double min = query.getMin(i);
            if (max < min) {
                throw new IllegalArgumentException("max: " + max + " < min: " + min + ", axis: " + i + ", query: " + query);
            }
        }
    }
    
    public List<DistanceResult<T>> nearestNeighbour(final DistanceCalculator<T> dc, final NodeFilter<T> filter, final int maxHits, final PointND p) {
        if (this.isEmpty()) {
            return Collections.emptyList();
        }
        final NearestNeighbour<T> nn = new NearestNeighbour<T>(this.converter, filter, maxHits, this.root, dc, p);
        return nn.find();
    }
    
    private class LeafNodeFactory implements NodeFactory<LeafNode<T>>
    {
        @Override
        public LeafNode<T> create(final Object[] data) {
            return new LeafNode<T>(data);
        }
    }
    
    private class InternalNodeFactory implements NodeFactory<InternalNode<T>>
    {
        @Override
        public InternalNode<T> create(final Object[] data) {
            return new InternalNode<T>(data);
        }
    }
    
    private class Finder implements Iterator<T>
    {
        private MBR mbr;
        private List<T> ts;
        private List<Node<T>> toVisit;
        private T next;
        private int visitedNodes;
        private int dataNodesVisited;
        
        public Finder(final MBR mbr) {
            this.ts = new ArrayList<T>();
            this.toVisit = new ArrayList<Node<T>>();
            this.visitedNodes = 0;
            this.dataNodesVisited = 0;
            this.mbr = mbr;
            this.toVisit.add(PRTree.this.root);
            this.findNext();
        }
        
        @Override
        public boolean hasNext() {
            return this.next != null;
        }
        
        @Override
        public T next() {
            final T toReturn = this.next;
            this.findNext();
            return toReturn;
        }
        
        private void findNext() {
            while (this.ts.isEmpty() && !this.toVisit.isEmpty()) {
                final Node<T> n = this.toVisit.remove(this.toVisit.size() - 1);
                ++this.visitedNodes;
                n.expand(this.mbr, PRTree.this.converter, this.ts, this.toVisit);
            }
            if (this.ts.isEmpty()) {
                this.next = null;
            }
            else {
                this.next = this.ts.remove(this.ts.size() - 1);
                ++this.dataNodesVisited;
            }
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }
}
