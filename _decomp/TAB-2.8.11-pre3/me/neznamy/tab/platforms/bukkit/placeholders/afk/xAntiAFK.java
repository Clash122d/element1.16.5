// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.placeholders.afk;

import org.bukkit.entity.Player;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.AFKProvider;

public class xAntiAFK implements AFKProvider
{
    @Override
    public boolean isAFK(final TabPlayer p) throws Exception {
        return (boolean)Class.forName("ch.soolz.xantiafk.xAntiAFKAPI").getMethod("isAfk", Player.class).invoke(null, p.getPlayer());
    }
}
