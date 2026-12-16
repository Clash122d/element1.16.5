// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import net.citizensnpcs.api.ai.event.CancelReason;
import org.bukkit.World;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.block.Block;
import java.util.List;
import net.citizensnpcs.util.NMS;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.ai.TargetType;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.api.ai.NavigatorParameters;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.ai.AbstractPathStrategy;

public class MCNavigationStrategy extends AbstractPathStrategy
{
    private final Entity entity;
    private final MCNavigator navigator;
    private final NavigatorParameters parameters;
    private final Location target;
    private static final Location HANDLE_LOCATION;
    
    MCNavigationStrategy(final NPC npc, final Iterable<Vector> path, final NavigatorParameters params) {
        super(TargetType.LOCATION);
        final List<Vector> list = Lists.newArrayList((Iterable)path);
        this.target = list.get(list.size() - 1).toLocation(npc.getStoredLocation().getWorld());
        this.parameters = params;
        this.entity = npc.getEntity();
        this.navigator = NMS.getTargetNavigator(npc.getEntity(), list, params);
    }
    
    MCNavigationStrategy(final NPC npc, Location dest, final NavigatorParameters params) {
        super(TargetType.LOCATION);
        if (!MinecraftBlockExaminer.canStandIn(dest.getBlock())) {
            dest = MinecraftBlockExaminer.findValidLocationAbove(dest, 2);
        }
        this.target = Util.getCenterLocation(dest.getBlock());
        this.parameters = params;
        this.entity = npc.getEntity();
        this.navigator = NMS.getTargetNavigator(this.entity, this.target, params);
    }
    
    @Override
    public Location getCurrentDestination() {
        final Location dest = NMS.getDestination(this.entity);
        return (dest != null) ? dest : this.target.clone();
    }
    
    @Override
    public Iterable<Vector> getPath() {
        return this.navigator.getPath();
    }
    
    @Override
    public Location getTargetAsLocation() {
        return this.target;
    }
    
    @Override
    public TargetType getTargetType() {
        return TargetType.LOCATION;
    }
    
    @Override
    public void stop() {
        this.navigator.stop();
    }
    
    @Override
    public String toString() {
        return "MCNavigationStrategy [target=" + this.target + "]";
    }
    
    @Override
    public boolean update() {
        if (this.navigator.getCancelReason() != null) {
            this.setCancelReason(this.navigator.getCancelReason());
        }
        if (this.getCancelReason() != null) {
            return true;
        }
        final boolean wasFinished = this.navigator.update();
        final Location loc = this.entity.getLocation(MCNavigationStrategy.HANDLE_LOCATION);
        final double dX = this.target.getX() - loc.getX();
        final double dZ = this.target.getZ() - loc.getZ();
        final double dY = this.target.getY() - loc.getY();
        final double xzDistance = Math.sqrt(dX * dX + dZ * dZ);
        if (Math.abs(dY) < 1.0 && xzDistance <= this.parameters.distanceMargin()) {
            this.stop();
            return true;
        }
        if (this.navigator.getCancelReason() != null) {
            this.setCancelReason(this.navigator.getCancelReason());
            return true;
        }
        return wasFinished;
    }
    
    static {
        HANDLE_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
    
    public interface MCNavigator
    {
        CancelReason getCancelReason();
        
        Iterable<Vector> getPath();
        
        void stop();
        
        boolean update();
    }
}
