// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

import org.bukkit.command.defaults.BukkitCommand;
import org.by1337.blib.BLib;

public interface BukkitCommandRegister
{
    default BukkitCommandRegister getInstance() {
        return BLib.getApi().getBukkitCommandRegister();
    }
    
    void register(final BukkitCommand p0);
    
    void unregister(final BukkitCommand p0);
}
