// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar;

import java.util.PriorityQueue;
import com.google.common.collect.Maps;
import com.google.common.base.Supplier;
import java.util.Queue;
import java.util.Map;

public class SimpleAStarStorage implements AStarStorage
{
    private final Map<AStarNode, Float> closed;
    private final Map<AStarNode, Float> open;
    private final Queue<AStarNode> queue;
    public static final Supplier<AStarStorage> FACTORY;
    
    public SimpleAStarStorage() {
        this.closed = Maps.newHashMapWithExpectedSize(512);
        this.open = Maps.newHashMapWithExpectedSize(128);
        this.queue = new PriorityQueue<AStarNode>(128);
    }
    
    @Override
    public void close(final AStarNode node) {
        this.open.remove(node);
        this.closed.put(node, node.g);
    }
    
    @Override
    public AStarNode getBestNode() {
        return this.queue.peek();
    }
    
    @Override
    public void open(final AStarNode node) {
        this.queue.offer(node);
        this.open.put(node, node.g);
        this.closed.remove(node);
    }
    
    @Override
    public AStarNode removeBestNode() {
        return this.queue.poll();
    }
    
    @Override
    public boolean shouldExamine(final AStarNode neighbour) {
        Float openG = this.open.get(neighbour);
        if (openG != null && openG > neighbour.g) {
            this.open.remove(neighbour);
            openG = null;
        }
        Float closedG = this.closed.get(neighbour);
        if (closedG != null && closedG > neighbour.g) {
            this.closed.remove(neighbour);
            closedG = null;
        }
        return closedG == null && openG == null;
    }
    
    @Override
    public String toString() {
        return "SimpleAStarStorage [closed=" + this.closed + ", open=" + this.open + "]";
    }
    
    static {
        FACTORY = (Supplier)new Supplier<AStarStorage>() {
            public AStarStorage get() {
                return new SimpleAStarStorage();
            }
        };
    }
}
