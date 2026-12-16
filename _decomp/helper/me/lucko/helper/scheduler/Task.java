// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler;

import me.lucko.helper.utils.annotation.NonnullByDefault;
import me.lucko.helper.terminable.Terminable;

@NonnullByDefault
public interface Task extends Terminable
{
    int getTimesRan();
    
    boolean stop();
    
    int getBukkitId();
    
    default void close() {
        this.stop();
    }
}
