// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib;

import java.lang.reflect.Method;
import org.bukkit.World;

public enum ServerType
{
    Bukkit, 
    Spigot, 
    Paper, 
    Other;
    
    static ServerType type;
    
    static {
        ServerType.type = ServerType.Bukkit;
        try {
            for (final Method one : World.class.getMethods()) {
                if (one.getName().equalsIgnoreCase("spigot")) {
                    ServerType.type = ServerType.Spigot;
                    break;
                }
            }
        }
        catch (final Throwable t) {}
        try {
            for (final Method one : World.class.getMethods()) {
                if (one.getName().equalsIgnoreCase("getChunkAtAsync")) {
                    ServerType.type = ServerType.Paper;
                    break;
                }
            }
        }
        catch (final Throwable t2) {}
    }
}
