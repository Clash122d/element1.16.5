// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import java.util.Collections;
import net.citizensnpcs.api.astar.Agent;
import net.citizensnpcs.api.npc.NPC;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import org.bukkit.World;
import java.util.Iterator;
import com.google.common.collect.Lists;
import com.google.common.collect.Iterables;
import org.bukkit.util.Vector;
import java.util.Collection;
import org.bukkit.block.Block;
import java.util.List;
import net.citizensnpcs.api.astar.Plan;

public class Path implements Plan
{
    private List<Block> blockList;
    private int index;
    private final PathEntry[] path;
    
    public Path(final Collection<Vector> vector) {
        this.index = 0;
        this.path = (PathEntry[])Iterables.toArray(Iterables.transform((Iterable)vector, input -> new PathEntry(input, (List)Collections.emptyList())), (Class)PathEntry.class);
    }
    
    Path(final Iterable<VectorNode> unfiltered) {
        this.index = 0;
        this.path = this.cull(unfiltered);
    }
    
    private PathEntry[] cull(final Iterable<VectorNode> unfiltered) {
        final List<PathEntry> path = Lists.newArrayList();
        for (final VectorNode node : unfiltered) {
            for (final Vector vector : node.getPathVectors()) {
                path.add(new PathEntry(vector, (List)node.callbacks));
            }
        }
        return path.toArray(new PathEntry[path.size()]);
    }
    
    public List<Block> getBlocks(final World world) {
        return Arrays.asList(this.path).stream().map(p -> world.getBlockAt(p.vector.getBlockX(), p.vector.getBlockY(), p.vector.getBlockZ())).collect((Collector<? super Object, ?, List<Block>>)Collectors.toList());
    }
    
    public Vector getCurrentVector() {
        return this.path[this.index].vector;
    }
    
    public Iterable<Vector> getPath() {
        return Iterables.transform((Iterable)Arrays.asList(this.path), input -> input.vector);
    }
    
    @Override
    public boolean isComplete() {
        return this.index >= this.path.length;
    }
    
    public void run(final NPC npc) {
        this.path[this.index].run(npc);
    }
    
    @Override
    public String toString() {
        return Arrays.toString(this.path);
    }
    
    @Override
    public void update(final Agent agent) {
        if (this.isComplete()) {
            return;
        }
        this.path[this.index].onComplete((NPC)agent);
        ++this.index;
    }
    
    private class PathEntry
    {
        final List<PathPoint.PathCallback> callbacks;
        final Vector vector;
        
        private PathEntry(final Vector vector, final List<PathPoint.PathCallback> callbacks) {
            this.vector = vector;
            this.callbacks = callbacks;
        }
        
        public void onComplete(final NPC npc) {
            if (this.callbacks == null) {
                return;
            }
            final Block current = npc.getEntity().getWorld().getBlockAt(this.vector.getBlockX(), this.vector.getBlockY(), this.vector.getBlockZ());
            for (final PathPoint.PathCallback callback : this.callbacks) {
                callback.onReached(npc, current);
            }
        }
        
        public void run(final NPC npc) {
            if (this.callbacks == null) {
                return;
            }
            final Block current = npc.getEntity().getWorld().getBlockAt(this.vector.getBlockX(), this.vector.getBlockY(), this.vector.getBlockZ());
            for (final PathPoint.PathCallback callback : this.callbacks) {
                if (Path.this.blockList == null) {
                    Path.this.blockList = Lists.transform((List)Arrays.asList(Path.this.path), input -> npc.getEntity().getWorld().getBlockAt(input.vector.getBlockX(), input.vector.getBlockY(), input.vector.getBlockZ()));
                }
                callback.run(npc, current, Path.this.blockList, Path.this.index);
            }
        }
        
        @Override
        public String toString() {
            return this.vector.toString();
        }
    }
}
