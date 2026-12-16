// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.refresher;

import org.bukkit.entity.Player;

public interface SkinRefresher
{
    public static final SkinRefresher NO_OP = player -> {};
    
    void refresh(final Player player);
}
