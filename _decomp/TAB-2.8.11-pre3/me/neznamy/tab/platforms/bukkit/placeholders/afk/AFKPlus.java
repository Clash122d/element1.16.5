// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.placeholders.afk;

import java.util.UUID;
import org.bukkit.Bukkit;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.AFKProvider;

public class AFKPlus implements AFKProvider
{
    @Override
    public boolean isAFK(final TabPlayer p) throws Exception {
        final Object AFKPlus = Bukkit.getPluginManager().getPlugin("AFKPlus");
        final Object AFKPlusPlayer = AFKPlus.getClass().getMethod("getPlayer", UUID.class).invoke(AFKPlus, p.getUniqueId());
        return (boolean)AFKPlusPlayer.getClass().getMethod("isAFK", (Class<?>[])new Class[0]).invoke(AFKPlusPlayer, new Object[0]);
    }
}
