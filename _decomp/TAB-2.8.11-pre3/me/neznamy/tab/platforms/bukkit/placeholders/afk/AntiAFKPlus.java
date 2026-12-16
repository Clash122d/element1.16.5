// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.placeholders.afk;

import org.bukkit.entity.Player;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.AFKProvider;

public class AntiAFKPlus implements AFKProvider
{
    @Override
    public boolean isAFK(final TabPlayer p) throws Exception {
        final Object api = Class.forName("de.kinglol12345.AntiAFKPlus.api.AntiAFKPlusAPI").getDeclaredMethod("getAPI", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        return (boolean)api.getClass().getMethod("isAFK", Player.class).invoke(api, p.getPlayer());
    }
}
