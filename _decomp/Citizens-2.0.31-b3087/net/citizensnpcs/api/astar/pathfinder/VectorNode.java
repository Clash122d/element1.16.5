// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import com.google.common.collect.ImmutableList;
import net.citizensnpcs.api.util.SpigotUtil;
import java.util.Iterator;
import net.citizensnpcs.api.astar.Plan;
import com.google.common.collect.Lists;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import java.util.List;
import net.citizensnpcs.api.astar.AStarNode;

public class VectorNode extends AStarNode implements PathPoint
{
    private float blockCost;
    List<PathCallback> callbacks;
    private final PathInfo info;
    Vector location;
    Vector locationCache;
    List<Vector> pathVectors;
    private static final BlockExaminer[] EMPTY_BLOCK_EXAMINER;
    private static final float TIEBREAKER = 1.001f;
    
    public VectorNode(final VectorGoal goal, final Location location, final BlockSource source, final BlockExaminer... examiners) {
        this(null, goal, location.toVector(), source, examiners);
    }
    
    public VectorNode(final VectorNode parent, final Vector location, final PathInfo info) {
        super(parent);
        this.blockCost = -1.0f;
        this.location = new Vector(location.getBlockX(), location.getBlockY(), location.getBlockZ());
        this.info = info;
    }
    
    public VectorNode(final VectorNode parent, final VectorGoal goal, final Vector location, final BlockSource source, final BlockExaminer... examiners) {
        this(parent, location, new PathInfo(source, (examiners == null) ? VectorNode.EMPTY_BLOCK_EXAMINER : examiners, goal));
    }
    
    @Override
    public void addCallback(final PathCallback callback) {
        if (this.callbacks == null) {
            this.callbacks = Lists.newArrayList();
        }
        this.callbacks.add(callback);
    }
    
    @Override
    public Plan buildPlan() {
        return new Path(this.getParents());
    }
    
    @Override
    public VectorNode createAtOffset(final Vector mod) {
        return new VectorNode(this, mod, this.info);
    }
    
    public float distance(final VectorNode to) {
        return (float)this.location.distance(to.location);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final VectorNode other = (VectorNode)obj;
        if (this.location == null) {
            if (other.location != null) {
                return false;
            }
        }
        else if (!this.location.equals((Object)other.location)) {
            return false;
        }
        return true;
    }
    
    private float getBlockCost() {
        if (this.blockCost == -1.0f) {
            this.blockCost = 0.0f;
            for (final BlockExaminer examiner : this.info.examiners) {
                this.blockCost += examiner.getCost(this.info.blockSource, this);
            }
        }
        return this.blockCost;
    }
    
    @Override
    public Vector getGoal() {
        return this.info.goal.getGoalVector();
    }
    
    @Override
    public Iterable<AStarNode> getNeighbours() {
        List<PathPoint> neighbours = null;
        for (final BlockExaminer examiner : this.info.examiners) {
            if (examiner instanceof NeighbourGeneratorBlockExaminer) {
                neighbours = ((NeighbourGeneratorBlockExaminer)examiner).getNeighbours(this.info.blockSource, this);
                break;
            }
        }
        if (neighbours == null) {
            neighbours = this.getNeighbours(this.info.blockSource, this);
        }
        final List<AStarNode> nodes = Lists.newArrayList();
        for (final PathPoint sub : neighbours) {
            if (!this.isPassable(sub)) {
                continue;
            }
            nodes.add((AStarNode)sub);
        }
        return nodes;
    }
    
    public List<PathPoint> getNeighbours(final BlockSource source, final PathPoint point) {
        return this.getNeighbours(source, point, true);
    }
    
    public List<PathPoint> getNeighbours(final BlockSource source, final PathPoint point, final boolean checkPassable) {
        final List<PathPoint> neighbours = Lists.newArrayList();
        for (int x = -1; x <= 1; ++x) {
            for (int y = -1; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    if (x != 0 || y != 0 || z != 0) {
                        final int modY = this.location.getBlockY() + y;
                        if (SpigotUtil.checkYSafe(modY, source.getWorld())) {
                            final Vector mod = new Vector(this.location.getX() + x, (double)modY, this.location.getZ() + z);
                            if (!mod.equals((Object)this.location)) {
                                if (x != 0 && z != 0 && checkPassable) {
                                    if (!this.isPassable(point.createAtOffset(new Vector(this.location.getX() + x, (double)modY, this.location.getZ())))) {
                                        continue;
                                    }
                                    if (!this.isPassable(point.createAtOffset(new Vector(this.location.getX(), (double)modY, this.location.getZ() + z)))) {
                                        continue;
                                    }
                                }
                                neighbours.add(point.createAtOffset(mod));
                            }
                        }
                    }
                }
            }
        }
        return neighbours;
    }
    
    @Override
    public PathPoint getParentPoint() {
        return (PathPoint)this.getParent();
    }
    
    @Override
    public List<Vector> getPathVectors() {
        return (List<Vector>)((this.pathVectors != null) ? this.pathVectors : ImmutableList.of((Object)this.location));
    }
    
    @Override
    public Vector getVector() {
        if (this.locationCache == null) {
            this.locationCache = this.location.clone();
        }
        return this.locationCache.setX(this.location.getBlockX()).setY(this.location.getBlockY()).setZ(this.location.getBlockZ());
    }
    
    @Override
    public int hashCode() {
        return 31 + ((this.location == null) ? 0 : this.location.hashCode());
    }
    
    public float heuristicDistance(final Vector goal) {
        return (float)(this.location.distance(goal) + this.getBlockCost()) * 1.001f;
    }
    
    private boolean isPassable(final PathPoint mod) {
        boolean passable = false;
        for (final BlockExaminer examiner : this.info.examiners) {
            final BlockExaminer.PassableState state = examiner.isPassable(this.info.blockSource, mod);
            if (state != BlockExaminer.PassableState.IGNORE) {
                passable = (state == BlockExaminer.PassableState.PASSABLE);
            }
        }
        return passable;
    }
    
    @Override
    public void setPathVectors(final List<Vector> vectors) {
        this.pathVectors = vectors;
    }
    
    @Override
    public void setVector(final Vector vector) {
        this.location = vector;
    }
    
    static {
        EMPTY_BLOCK_EXAMINER = new BlockExaminer[0];
    }
    
    private static class PathInfo
    {
        private final BlockSource blockSource;
        private final BlockExaminer[] examiners;
        private final VectorGoal goal;
        
        private PathInfo(final BlockSource source, final BlockExaminer[] examiners, final VectorGoal goal) {
            this.blockSource = source;
            this.examiners = examiners;
            this.goal = goal;
        }
    }
}
