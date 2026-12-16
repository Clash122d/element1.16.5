// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.queue.sign;

import me.realized.duels.api.queue.DQueue;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Location;

public interface QueueSign
{
    @NotNull
    Location getLocation();
    
    @NotNull
    DQueue getQueue();
    
    boolean isRemoved();
}
