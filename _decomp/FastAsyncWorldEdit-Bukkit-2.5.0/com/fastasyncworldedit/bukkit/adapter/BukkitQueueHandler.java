// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import co.aikar.timings.Timings;
import com.fastasyncworldedit.bukkit.listener.ChunkListener;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import com.fastasyncworldedit.core.queue.implementation.QueueHandler;

public class BukkitQueueHandler extends QueueHandler
{
    private volatile boolean timingsEnabled;
    private static boolean alertTimingsChange;
    private static Method timingsCheck;
    private static Field asyncCatcher;
    
    @Override
    public void startSet(final boolean parallel) {
        ChunkListener.physicsFreeze = true;
        if (parallel) {
            try {
                BukkitQueueHandler.asyncCatcher.setBoolean(BukkitQueueHandler.asyncCatcher, false);
                this.timingsEnabled = Timings.isTimingsEnabled();
                if (this.timingsEnabled) {
                    if (BukkitQueueHandler.alertTimingsChange) {
                        BukkitQueueHandler.alertTimingsChange = false;
                    }
                    Timings.setTimingsEnabled(false);
                    BukkitQueueHandler.timingsCheck.invoke(null, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public void endSet(final boolean parallel) {
        ChunkListener.physicsFreeze = false;
        if (parallel) {
            try {
                BukkitQueueHandler.asyncCatcher.setBoolean(BukkitQueueHandler.asyncCatcher, true);
                if (this.timingsEnabled) {
                    Timings.setTimingsEnabled(true);
                    BukkitQueueHandler.timingsCheck.invoke(null, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    static {
        BukkitQueueHandler.alertTimingsChange = true;
        try {
            (BukkitQueueHandler.timingsCheck = Class.forName("co.aikar.timings.TimingsManager").getDeclaredMethod("recheckEnabled", (Class<?>[])new Class[0])).setAccessible(true);
        }
        catch (final Throwable t) {}
        try {
            (BukkitQueueHandler.asyncCatcher = Class.forName("org.spigotmc.AsyncCatcher").getDeclaredField("enabled")).setAccessible(true);
        }
        catch (final Throwable t2) {}
    }
}
