// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.visitor;

import com.google.common.collect.Lists;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.operation.RunContext;
import com.fastasyncworldedit.core.math.IntTriple;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Map;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.List;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.operation.Operation;

public abstract class DFSVisitor implements Operation
{
    private final RegionFunction function;
    private final List<BlockVector3> directions;
    private final Map<Node, AtomicInteger> visited;
    private final ArrayDeque<NodePair> queue;
    private final HashSet<Node> hashQueue;
    private final int maxDepth;
    private final int maxBranch;
    private int affected;
    
    public DFSVisitor(final RegionFunction function) {
        this(function, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
    
    public DFSVisitor(final RegionFunction function, final int maxDepth, final int maxBranching) {
        this.directions = new ArrayList<BlockVector3>();
        this.affected = 0;
        this.queue = new ArrayDeque<NodePair>();
        this.hashQueue = new LinkedHashSet<Node>();
        this.visited = new LinkedHashMap<Node, AtomicInteger>();
        this.function = function;
        this.directions.add(BlockVector3.UNIT_MINUS_Y);
        this.directions.add(BlockVector3.UNIT_Y);
        this.directions.add(BlockVector3.UNIT_MINUS_X);
        this.directions.add(BlockVector3.UNIT_X);
        this.directions.add(BlockVector3.UNIT_MINUS_Z);
        this.directions.add(BlockVector3.UNIT_Z);
        this.maxDepth = maxDepth;
        this.maxBranch = maxBranching;
    }
    
    public abstract boolean isVisitable(final BlockVector3 from, final BlockVector3 to);
    
    public List<BlockVector3> getDirections() {
        return this.directions;
    }
    
    private IntTriple[] getIntDirections() {
        final IntTriple[] array = new IntTriple[this.directions.size()];
        for (int i = 0; i < array.length; ++i) {
            final BlockVector3 dir = this.directions.get(i);
            array[i] = new IntTriple(dir.getBlockX(), dir.getBlockY(), dir.getBlockZ());
        }
        return array;
    }
    
    public void visit(final BlockVector3 pos) {
        final Node node = new Node(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ());
        if (!this.hashQueue.contains(node)) {
            this.isVisitable(pos, pos);
            this.queue.addFirst(new NodePair(null, node, 0));
            this.hashQueue.add(node);
        }
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        final MutableBlockVector3 mutable2 = new MutableBlockVector3();
        final IntTriple[] dirs = this.getIntDirections();
        while (!this.queue.isEmpty()) {
            final NodePair current = this.queue.poll();
            final Node from = current.to;
            this.hashQueue.remove(from);
            if (this.visited.containsKey(from)) {
                continue;
            }
            mutable.mutX(from.getX());
            mutable.mutY(from.getY());
            mutable.mutZ(from.getZ());
            this.function.apply(mutable);
            int countAdd = 0;
            int countAttempt = 0;
            for (final IntTriple direction : dirs) {
                mutable2.mutX(from.getX() + direction.x());
                mutable2.mutY(from.getY() + direction.y());
                mutable2.mutZ(from.getZ() + direction.z());
                if (this.isVisitable(mutable, mutable2)) {
                    final Node adjacent = new Node(mutable2.getBlockX(), mutable2.getBlockY(), mutable2.getBlockZ());
                    if (!adjacent.equals(current.from)) {
                        final AtomicInteger adjacentCount = this.visited.get(adjacent);
                        if (adjacentCount == null) {
                            if (countAdd++ < this.maxBranch) {
                                if (!this.hashQueue.contains(adjacent)) {
                                    if (current.depth == this.maxDepth) {
                                        ++countAttempt;
                                    }
                                    else {
                                        this.hashQueue.add(adjacent);
                                        this.queue.addFirst(new NodePair(from, adjacent, current.depth + 1));
                                    }
                                }
                                else {
                                    ++countAttempt;
                                }
                            }
                            else {
                                ++countAttempt;
                            }
                        }
                        else if (adjacentCount.decrementAndGet() == 0) {
                            this.visited.remove(adjacent);
                        }
                        else if (this.hashQueue.contains(adjacent)) {
                            ++countAttempt;
                        }
                    }
                }
            }
            if (countAttempt > 0) {
                this.visited.put(from, new AtomicInteger(countAttempt));
            }
            ++this.affected;
        }
        return null;
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public Iterable<Component> getStatusMessages() {
        return Lists.newArrayList((Object[])new Component[] { Caption.of("fawe.worldedit.visitor.visitor.block", TextComponent.of(this.getAffected())) });
    }
    
    public int getAffected() {
        return this.affected;
    }
    
    public static final class Node
    {
        private int x;
        private int y;
        private int z;
        
        public Node(final int x, final int y, final int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        private void set(final int x, final int y, final int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        private void set(final Node node) {
            this.x = node.x;
            this.y = node.y;
            this.z = node.z;
        }
        
        @Override
        public int hashCode() {
            return this.x ^ this.z << 12 ^ this.y << 24;
        }
        
        private int getX() {
            return this.x;
        }
        
        private int getY() {
            return this.y;
        }
        
        private int getZ() {
            return this.z;
        }
        
        @Override
        public String toString() {
            return this.x + "," + this.y + "," + this.z;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null) {
                return false;
            }
            final Node other = (Node)obj;
            return other.x == this.x && other.z == this.z && other.y == this.y;
        }
    }
    
    record NodePair(Node from, Node to, int depth) {}
}
