// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;

class LeafBuilder
{
    private final int dimensions;
    private final int branchFactor;
    
    public LeafBuilder(final int dimensions, final int branchFactor) {
        this.dimensions = dimensions;
        this.branchFactor = branchFactor;
    }
    
    public <T, N> void buildLeafs(final Collection<? extends T> ls, final NodeComparators<T> comparators, final NodeFactory<N> nf, final List<N> leafNodes) {
        final List<NodeUsage<T>> nodes = new ArrayList<NodeUsage<T>>(ls.size());
        for (final T t : ls) {
            nodes.add(new NodeUsage<T>(t, 1));
        }
        final Circle<Noder<T, N>> getters = new Circle<Noder<T, N>>(this.dimensions * 2);
        for (int i = 0; i < this.dimensions; ++i) {
            this.addGetterAndSplitter(nodes, comparators.getMinComparator(i), getters);
        }
        for (int i = 0; i < this.dimensions; ++i) {
            this.addGetterAndSplitter(nodes, comparators.getMaxComparator(i), getters);
        }
        this.getLeafs(1, ls.size(), getters, nf, leafNodes);
    }
    
    private <T, N> void addGetterAndSplitter(final List<NodeUsage<T>> nodes, final Comparator<T> tcomp, final Circle<Noder<T, N>> getters) {
        final Comparator<NodeUsage<T>> comp = new NodeUsageComparator<T>(tcomp);
        Collections.sort(nodes, comp);
        final List<NodeUsage<T>> sortedNodes = new ArrayList<NodeUsage<T>>(nodes);
        getters.add(new Noder<T, N>((List)sortedNodes));
    }
    
    private <T, N> void getLeafs(final int id, final int totalNumberOfElements, final Circle<Noder<T, N>> getters, final NodeFactory<N> nf, final List<N> leafNodes) {
        final List<Partition> partitionsToExpand = new ArrayList<Partition>();
        final int[] pos = new int[2 * this.dimensions];
        partitionsToExpand.add(new Partition(id, totalNumberOfElements, pos));
        while (!partitionsToExpand.isEmpty()) {
            final Partition p = partitionsToExpand.remove(0);
            getters.reset();
            for (int i = 0; i < getters.getNumElements(); ++i) {
                final int nodesToGet = Math.min(p.numElementsLeft, this.branchFactor);
                if (nodesToGet == 0) {
                    break;
                }
                final Noder<T, N> noder = getters.getNext();
                leafNodes.add((N)((Noder<Object, Object>)noder).getNextNode(p, i, nodesToGet, nf));
                p.numElementsLeft -= nodesToGet;
            }
            if (p.numElementsLeft > 0) {
                final int splitPos = this.getSplitPos(p.id) % getters.getNumElements();
                final Noder<T, N> s = getters.get(splitPos);
                ((Noder<Object, Object>)s).split(p, splitPos, p.numElementsLeft, p.id, 2 * p.id, 2 * p.id + 1, partitionsToExpand);
            }
        }
    }
    
    private int getSplitPos(int n) {
        int splitPos;
        for (splitPos = 0; n >= 2; n >>= 1, ++splitPos) {}
        return splitPos;
    }
    
    private static class NodeUsageComparator<T> implements Comparator<NodeUsage<T>>
    {
        private Comparator<T> sorter;
        
        public NodeUsageComparator(final Comparator<T> sorter) {
            this.sorter = sorter;
        }
        
        @Override
        public int compare(final NodeUsage<T> n1, final NodeUsage<T> n2) {
            return this.sorter.compare(n1.getData(), n2.getData());
        }
    }
    
    private static class Noder<T, N>
    {
        private final List<NodeUsage<T>> data;
        
        private Noder(final List<NodeUsage<T>> data) {
            this.data = data;
        }
        
        private N getNextNode(final Partition p, final int gi, final int maxObjects, final NodeFactory<N> nf) {
            final Object[] nodeData = new Object[maxObjects];
            final int s = this.data.size();
            for (int i = 0; i < maxObjects; ++i) {
                while (p.currentPositions[gi] < s && this.isUsedNode(p, p.currentPositions[gi])) {
                    final int[] access$500 = p.currentPositions;
                    ++access$500[gi];
                }
                final NodeUsage<T> nu = this.data.set(p.currentPositions[gi], null);
                nodeData[i] = nu.getData();
                nu.use();
            }
            for (int i = 0; i < nodeData.length; ++i) {
                if (nodeData[i] == null) {
                    for (int j = 0; j < this.data.size(); ++j) {
                        System.err.println(j + ": " + this.data.get(j));
                    }
                    throw new NullPointerException("Null data found at: " + i);
                }
            }
            return nf.create(nodeData);
        }
        
        private boolean isUsedNode(final Partition p, final int pos) {
            final NodeUsage<T> nu = this.data.get(pos);
            return nu == null || nu.isUsed() || nu.getOwner() != p.id;
        }
        
        private void split(final Partition p, final int gi, final int nodesToMark, final int fromId, final int toId1, final int toId2, final List<Partition> partitionsToExpand) {
            final int sizePart2 = nodesToMark / 2;
            final int sizePart3 = nodesToMark - sizePart2;
            final int startPos = p.currentPositions[gi];
            final int startPos2 = this.markPart(sizePart3, fromId, toId1, startPos);
            this.markPart(sizePart2, fromId, toId2, startPos2);
            partitionsToExpand.add(0, new Partition(toId1, sizePart3, p.currentPositions));
            final int[] pos = p.currentPositions.clone();
            pos[gi] = startPos2;
            partitionsToExpand.add(1, new Partition(toId2, sizePart2, pos));
        }
        
        private int markPart(int numToMark, final int fromId, final int toId, int startPos) {
            while (numToMark > 0) {
                NodeUsage<T> nu;
                while ((nu = this.data.get(startPos)) == null || nu.getOwner() != fromId) {
                    ++startPos;
                }
                nu.changeOwner(toId);
                --numToMark;
            }
            return startPos;
        }
    }
    
    private static class Partition
    {
        private final int id;
        private int numElementsLeft;
        private int[] currentPositions;
        
        public Partition(final int id, final int numElementsLeft, final int[] currentPositions) {
            this.id = id;
            this.numElementsLeft = numElementsLeft;
            this.currentPositions = currentPositions;
        }
        
        @Override
        public String toString() {
            return this.getClass().getSimpleName() + "{id: " + this.id + ", numElementsLeft: " + this.numElementsLeft + ", currentPositions: " + Arrays.toString(this.currentPositions) + "}";
        }
    }
}
