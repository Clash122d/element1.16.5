// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.debug;

import java.util.List;
import org.bukkit.event.Cancellable;

public interface CancelLogging extends Cancellable
{
    List<CancelAttempt> getCancels();
}
