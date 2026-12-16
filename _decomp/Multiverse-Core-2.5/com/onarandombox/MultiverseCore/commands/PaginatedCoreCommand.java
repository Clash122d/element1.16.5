// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import org.bukkit.plugin.java.JavaPlugin;
import com.onarandombox.MultiverseCore.MultiverseCore;

public abstract class PaginatedCoreCommand<T> extends PaginatedCommand<T>
{
    protected MultiverseCore plugin;
    
    public PaginatedCoreCommand(final MultiverseCore plugin) {
        super(plugin);
        this.plugin = plugin;
    }
}
