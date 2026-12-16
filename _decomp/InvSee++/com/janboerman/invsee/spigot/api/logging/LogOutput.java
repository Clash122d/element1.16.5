// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.logging;

import com.janboerman.invsee.spigot.api.target.Target;
import java.util.UUID;
import org.bukkit.plugin.Plugin;

public interface LogOutput
{
    default LogOutput make(final Plugin plugin, final UUID spectatorId, final String spectatorName, final Target target, final LogOptions logOptions) {
        if (LogOptions.isEmpty(logOptions)) {
            return NoOutput.INSTANCE;
        }
        return LogOutputImpl.of(plugin, spectatorId, spectatorName, target, logOptions);
    }
    
    void log(final Difference difference);
    
    void close();
    
    default void closeGlobal() {
        LogFileHandlers.closeGlobalHandler();
    }
}
