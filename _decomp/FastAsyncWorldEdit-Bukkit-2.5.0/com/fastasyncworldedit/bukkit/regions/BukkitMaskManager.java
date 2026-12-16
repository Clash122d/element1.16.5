// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions;

import org.bukkit.permissions.Permissible;
import com.fastasyncworldedit.core.regions.FaweMaskManager;

public abstract class BukkitMaskManager extends FaweMaskManager
{
    public BukkitMaskManager(final String plugin) {
        super(plugin);
    }
    
    public boolean hasMemberPermission(final Permissible player) {
        return player.hasPermission("fawe." + this.getKey() + ".member");
    }
}
