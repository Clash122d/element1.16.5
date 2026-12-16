// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.placeholders.afk;

import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.AFKProvider;

public class None implements AFKProvider
{
    @Override
    public boolean isAFK(final TabPlayer p) {
        return false;
    }
}
