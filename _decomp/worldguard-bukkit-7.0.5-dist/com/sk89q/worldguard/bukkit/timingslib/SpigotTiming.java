// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.timingslib;

import org.bukkit.Bukkit;
import org.spigotmc.CustomTimingsHandler;

class SpigotTiming extends MCTiming
{
    private final CustomTimingsHandler timing;
    
    SpigotTiming(final String name) {
        this.timing = new CustomTimingsHandler(name);
    }
    
    @Override
    public MCTiming startTiming() {
        if (Bukkit.isPrimaryThread()) {
            this.timing.startTiming();
        }
        return this;
    }
    
    @Override
    public void stopTiming() {
        if (Bukkit.isPrimaryThread()) {
            this.timing.stopTiming();
        }
    }
}
