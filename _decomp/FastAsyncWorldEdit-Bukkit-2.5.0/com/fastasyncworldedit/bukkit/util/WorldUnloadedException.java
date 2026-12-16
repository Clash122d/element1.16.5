// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.util;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.WorldEditException;

public class WorldUnloadedException extends WorldEditException
{
    public WorldUnloadedException() {
        super(Caption.of("worldedit.error.world-unloaded", new Object[0]));
    }
    
    public WorldUnloadedException(final String name) {
        super(Caption.of("worldedit.error.named-world-unloaded", name));
    }
}
