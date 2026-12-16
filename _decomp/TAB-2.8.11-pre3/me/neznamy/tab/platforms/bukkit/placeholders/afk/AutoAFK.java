// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.placeholders.afk;

import java.lang.reflect.Field;
import java.util.HashMap;
import org.bukkit.Bukkit;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.AFKProvider;

public class AutoAFK implements AFKProvider
{
    @Override
    public boolean isAFK(final TabPlayer p) throws Exception {
        final Object plugin = Bukkit.getPluginManager().getPlugin("AutoAFK");
        final Field f = plugin.getClass().getDeclaredField("afkList");
        f.setAccessible(true);
        final HashMap<?, ?> map = (HashMap<?, ?>)f.get(plugin);
        return map.containsKey(p.getPlayer());
    }
}
