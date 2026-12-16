// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import org.bukkit.util.Vector;
import org.bukkit.Location;
import net.citizensnpcs.api.ai.event.CancelReason;

public interface PathStrategy
{
    void clearCancelReason();
    
    CancelReason getCancelReason();
    
    Location getCurrentDestination();
    
    Iterable<Vector> getPath();
    
    Location getTargetAsLocation();
    
    TargetType getTargetType();
    
    void stop();
    
    boolean update();
}
