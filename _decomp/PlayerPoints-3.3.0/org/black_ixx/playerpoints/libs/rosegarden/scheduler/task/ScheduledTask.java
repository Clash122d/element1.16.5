// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.scheduler.task;

import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public interface ScheduledTask
{
    void cancel();
    
    boolean isCancelled();
    
    RosePlugin getOwningPlugin();
    
    boolean isRunning();
    
    boolean isRepeating();
}
