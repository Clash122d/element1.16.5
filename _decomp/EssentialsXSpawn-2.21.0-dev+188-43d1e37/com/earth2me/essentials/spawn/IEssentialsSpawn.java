// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.spawn;

import org.bukkit.Location;
import org.bukkit.plugin.Plugin;

public interface IEssentialsSpawn extends Plugin
{
    void setSpawn(final Location loc, final String group);
    
    Location getSpawn(final String group);
}
