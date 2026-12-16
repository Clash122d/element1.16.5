// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import com.sk89q.worldedit.extension.platform.Watchdog;

class BukkitWatchdog implements Watchdog
{
    private final BukkitImplAdapter adapter;
    
    BukkitWatchdog(final BukkitImplAdapter adapter) {
        this.adapter = adapter;
    }
    
    @Override
    public void tick() {
        this.adapter.tickWatchdog();
    }
}
