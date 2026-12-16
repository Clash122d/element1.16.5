// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import org.bukkit.util.Vector;
import java.util.function.Function;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.api.ai.event.CancelReason;

public interface Navigator
{
    void cancelNavigation();
    
    void cancelNavigation(final CancelReason p0);
    
    boolean canNavigateTo(final Location p0);
    
    boolean canNavigateTo(final Location p0, final NavigatorParameters p1);
    
    NavigatorParameters getDefaultParameters();
    
    EntityTarget getEntityTarget();
    
    NavigatorParameters getLocalParameters();
    
    NPC getNPC();
    
    PathStrategy getPathStrategy();
    
    Location getTargetAsLocation();
    
    TargetType getTargetType();
    
    boolean isNavigating();
    
    boolean isPaused();
    
    void setPaused(final boolean p0);
    
    void setStraightLineTarget(final Entity p0, final boolean p1);
    
    void setStraightLineTarget(final Location p0);
    
    void setTarget(final Entity p0, final boolean p1);
    
    void setTarget(final Function<NavigatorParameters, PathStrategy> p0);
    
    void setTarget(final Iterable<Vector> p0);
    
    void setTarget(final Location p0);
}
