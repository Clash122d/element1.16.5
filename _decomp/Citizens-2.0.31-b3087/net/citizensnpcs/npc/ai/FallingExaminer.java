// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import org.bukkit.util.Vector;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.api.astar.pathfinder.BlockSource;
import com.google.common.collect.Maps;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import net.citizensnpcs.api.astar.pathfinder.PathPoint;
import java.util.Map;
import net.citizensnpcs.api.astar.pathfinder.BlockExaminer;

public class FallingExaminer implements BlockExaminer
{
    private final Map<PathPoint, Integer> fall;
    private final int maxFallDistance;
    private final MinecraftBlockExaminer mc;
    
    public FallingExaminer(final int maxFallDistance) {
        this.fall = Maps.newHashMap();
        this.mc = new MinecraftBlockExaminer();
        this.maxFallDistance = maxFallDistance;
    }
    
    @Override
    public float getCost(final BlockSource source, final PathPoint point) {
        return this.fall.containsKey(point) ? 0.25f : 0.0f;
    }
    
    @Override
    public PassableState isPassable(final BlockSource source, final PathPoint point) {
        final Vector pos = point.getVector();
        if (!SpigotUtil.checkYSafe(pos.getBlockY() - 1, source.getWorld())) {
            return PassableState.IGNORE;
        }
        if (this.fall.containsKey(point)) {
            return PassableState.PASSABLE;
        }
        if (!MinecraftBlockExaminer.canStandOn(source.getBlockAt(pos.getBlockX(), pos.getBlockY() - 1, pos.getBlockZ()))) {
            final Integer dist = this.fall.get(point.getParentPoint());
            if (dist == null && this.mc.isPassable(source, point.getParentPoint()) == PassableState.PASSABLE) {
                this.fall.put(point, 0);
                return PassableState.PASSABLE;
            }
            if (dist != null && pos.getBlockY() < point.getParentPoint().getVector().getBlockY() && pos.getBlockX() == point.getParentPoint().getVector().getBlockX() && pos.getBlockZ() == point.getParentPoint().getVector().getBlockZ() && dist < this.maxFallDistance) {
                this.fall.put(point, dist + 1);
                return PassableState.PASSABLE;
            }
        }
        return PassableState.IGNORE;
    }
}
