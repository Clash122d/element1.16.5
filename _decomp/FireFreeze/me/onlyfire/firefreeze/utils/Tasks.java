// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.utils;

import org.bukkit.plugin.Plugin;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.Bukkit;

public class Tasks
{
    public static void runAsync(final Runnable runnable) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)Firefreeze.getInstance(), runnable);
    }
}
