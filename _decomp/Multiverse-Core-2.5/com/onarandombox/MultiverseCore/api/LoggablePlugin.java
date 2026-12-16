// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import org.bukkit.Server;
import java.util.logging.Level;

public interface LoggablePlugin
{
    void log(final Level p0, final String p1);
    
    Server getServer();
}
