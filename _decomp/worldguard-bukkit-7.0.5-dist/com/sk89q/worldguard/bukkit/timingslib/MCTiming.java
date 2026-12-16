// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.timingslib;

public abstract class MCTiming implements AutoCloseable
{
    public abstract MCTiming startTiming();
    
    public abstract void stopTiming();
    
    @Override
    public void close() {
        this.stopTiming();
    }
}
