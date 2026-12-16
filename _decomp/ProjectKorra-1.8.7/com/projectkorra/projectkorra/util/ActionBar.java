// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.entity.Player;
import java.lang.reflect.Method;

public class ActionBar
{
    public static Method getHandle;
    
    public static boolean sendActionBar(final String message, final Player... players) {
        for (final Player player : players) {
            player.sendActionBar(message);
        }
        return true;
    }
    
    static {
        try {
            ActionBar.getHandle = ReflectionHandler.getMethod("CraftPlayer", ReflectionHandler.PackageType.CRAFTBUKKIT_ENTITY, "getHandle", (Class<?>[])new Class[0]);
        }
        catch (final ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
}
