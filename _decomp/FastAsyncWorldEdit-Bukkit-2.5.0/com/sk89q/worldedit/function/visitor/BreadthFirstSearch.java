// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.visitor;

import java.util.List;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.operation.RunContext;
import com.sk89q.worldedit.util.Direction;
import java.util.HashSet;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.Collection;
import com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.math.BlockVectorSet;
import com.fastasyncworldedit.core.queue.implementation.SingleThreadQueueExtent;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.operation.Operation;

public abstract class BreadthFirstSearch implements Operation
{
    public static final BlockVector3[] DEFAULT_DIRECTIONS;
    public static final BlockVector3[] DIAGONAL_DIRECTIONS;
    private final RegionFunction function;
    private final SingleThreadQueueExtent singleQueue;
    private BlockVectorSet queue;
    private BlockVectorSet visited;
    private BlockVector3[] directions;
    protected final int minY;
    protected final int maxY;
    private int affected;
    private int currentDepth;
    private final int maxDepth;
    private int maxBranch;
    
    public BreadthFirstSearch(final RegionFunction function) {
        this(function, Integer.MAX_VALUE, WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY(), WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY(), null);
    }
    
    public BreadthFirstSearch(final RegionFunction function, final int depth, final int minY, final int maxY) {
        this(function, depth, minY, maxY, null);
    }
    
    public BreadthFirstSearch(final RegionFunction function, final int maxDepth, final int minY, final int maxY, final Extent extent) {
        this.queue = new BlockVectorSet();
        this.visited = new BlockVectorSet();
        this.affected = 0;
        this.currentDepth = 0;
        this.maxBranch = Integer.MAX_VALUE;
        Preconditions.checkNotNull((Object)function);
        this.function = function;
        this.directions = BreadthFirstSearch.DEFAULT_DIRECTIONS;
        this.maxDepth = maxDepth;
        this.minY = minY;
        this.maxY = maxY;
        if (extent != null) {
            final ExtentTraverser<ParallelQueueExtent> queueTraverser = new ExtentTraverser(extent).find(ParallelQueueExtent.class);
            this.singleQueue = ((queueTraverser != null) ? ((SingleThreadQueueExtent)queueTraverser.get().getExtent()) : null);
        }
        else {
            this.singleQueue = null;
        }
    }
    
    public void setDirections(final BlockVector3... directions) {
        this.directions = directions;
    }
    
    public void setDirections(final Collection<BlockVector3> directions) {
        this.setDirections((BlockVector3[])directions.toArray(new BlockVector3[0]));
    }
    
    public Collection<BlockVector3> getDirections() {
        return Arrays.asList(this.directions);
    }
    
    public void addAxes() {
        final HashSet<BlockVector3> set = Sets.newHashSet((Object[])this.directions);
        set.add(BlockVector3.UNIT_MINUS_Y);
        set.add(BlockVector3.UNIT_Y);
        set.add(BlockVector3.UNIT_MINUS_X);
        set.add(BlockVector3.UNIT_X);
        set.add(BlockVector3.UNIT_MINUS_Z);
        set.add(BlockVector3.UNIT_Z);
        this.setDirections(set);
    }
    
    public void addDiagonal() {
        final HashSet<BlockVector3> set = Sets.newHashSet((Object[])this.directions);
        set.add(Direction.NORTHEAST.toBlockVector());
        set.add(Direction.SOUTHEAST.toBlockVector());
        set.add(Direction.SOUTHWEST.toBlockVector());
        set.add(Direction.NORTHWEST.toBlockVector());
        this.setDirections(set);
    }
    
    public void visit(final BlockVector3 position) {
        if (!this.visited.contains(position)) {
            this.queue.add(position);
            this.visited.add(position);
        }
    }
    
    private void visit(final BlockVector3 from, final BlockVector3 to) {
        if (!this.visited.contains(to)) {
            this.visited.add(to);
            if (this.isVisitable(from, to)) {
                this.queue.add(to);
            }
        }
    }
    
    public void setVisited(final BlockVectorSet set) {
        this.visited = set;
    }
    
    public BlockVectorSet getVisited() {
        return this.visited;
    }
    
    public boolean isVisited(final BlockVector3 pos) {
        return this.visited.contains(pos);
    }
    
    public void setMaxBranch(final int maxBranch) {
        this.maxBranch = maxBranch;
    }
    
    protected abstract boolean isVisitable(final BlockVector3 from, final BlockVector3 to);
    
    public int getAffected() {
        return this.affected;
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        final BlockVector3[] dirs = this.directions;
        BlockVectorSet tempQueue = new BlockVectorSet();
        final BlockVectorSet chunkLoadSet = new BlockVectorSet();
        this.currentDepth = 0;
        while (!this.queue.isEmpty() && this.currentDepth <= this.maxDepth) {
            int loadCount = 0;
            if (this.singleQueue != null && Settings.settings().QUEUE.PRELOAD_CHUNK_COUNT > 1) {
                int cx = Integer.MIN_VALUE;
                int cz = Integer.MIN_VALUE;
            Label_0292:
                for (final BlockVector3 from : this.queue) {
                    for (final BlockVector3 direction : dirs) {
                        if (loadCount > Settings.settings().QUEUE.PRELOAD_CHUNK_COUNT) {
                            break Label_0292;
                        }
                        final int x = from.getBlockX() + direction.getBlockX();
                        final int z = from.getBlockZ() + direction.getBlockX();
                        if (cx != (cx = x >> 4) || cz != (cz = z >> 4)) {
                            final int y = from.getBlockY() + direction.getBlockY();
                            if (y >= this.singleQueue.getMinY()) {
                                if (y <= this.singleQueue.getMaxY()) {
                                    if (!this.visited.contains(x, y, z)) {
                                        ++loadCount;
                                        chunkLoadSet.add(cx, 0, cz);
                                    }
                                }
                            }
                        }
                    }
                }
                for (final BlockVector3 chunk : chunkLoadSet) {
                    this.singleQueue.addChunkLoad(chunk.getBlockX(), chunk.getBlockZ());
                }
            }
            for (final BlockVector3 from2 : this.queue) {
                if (this.function.apply(from2)) {
                    ++this.affected;
                }
                for (int i = 0, j = 0; i < dirs.length && j < this.maxBranch; ++i) {
                    final BlockVector3 direction2 = dirs[i];
                    final int y2 = from2.getBlockY() + direction2.getY();
                    if (y2 >= this.minY) {
                        if (y2 <= this.maxY) {
                            final int x2 = from2.getBlockX() + direction2.getX();
                            final int z2 = from2.getBlockZ() + direction2.getZ();
                            if (!this.visited.contains(x2, y2, z2) && this.isVisitable(from2, mutable.setComponents(x2, y2, z2))) {
                                ++j;
                                this.visited.add(x2, y2, z2);
                                tempQueue.add(x2, y2, z2);
                            }
                        }
                    }
                }
            }
            if (this.currentDepth == this.maxDepth) {
                break;
            }
            final BlockVectorSet tmp = this.queue;
            this.queue = tempQueue;
            tmp.clear();
            tempQueue = tmp;
            ++this.currentDepth;
        }
        return null;
    }
    
    public int getDepth() {
        return this.currentDepth;
    }
    
    @Override
    public void cancel() {
        this.queue.clear();
        this.visited.clear();
        this.affected = 0;
    }
    
    @Override
    public Iterable<Component> getStatusMessages() {
        return (Iterable<Component>)ImmutableList.of((Object)Caption.of("worldedit.operation.affected.block", TextComponent.of(this.getAffected())));
    }
    
    static {
        (DEFAULT_DIRECTIONS = new BlockVector3[6])[0] = BlockVector3.UNIT_MINUS_Y;
        BreadthFirstSearch.DEFAULT_DIRECTIONS[1] = BlockVector3.UNIT_Y;
        BreadthFirstSearch.DEFAULT_DIRECTIONS[2] = BlockVector3.UNIT_MINUS_X;
        BreadthFirstSearch.DEFAULT_DIRECTIONS[3] = BlockVector3.UNIT_X;
        BreadthFirstSearch.DEFAULT_DIRECTIONS[4] = BlockVector3.UNIT_MINUS_Z;
        BreadthFirstSearch.DEFAULT_DIRECTIONS[5] = BlockVector3.UNIT_Z;
        final List<BlockVector3> list = new ArrayList<BlockVector3>();
        for (int x = -1; x <= 1; ++x) {
            for (int y = -1; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    if (x != 0 || y != 0 || z != 0) {
                        final BlockVector3 pos = BlockVector3.at(x, y, z);
                        if (!list.contains(pos)) {
                            list.add(pos);
                        }
                    }
                }
            }
        }
        list.sort((o1, o2) -> (int)Math.signum((float)(o1.lengthSq() - o2.lengthSq())));
        DIAGONAL_DIRECTIONS = list.toArray(new BlockVector3[0]);
    }
}
