// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.placeholders.afk;

import org.bukkit.entity.Player;
import me.neznamy.tab.api.TabPlayer;
import org.bukkit.Bukkit;
import me.neznamy.tab.api.AFKProvider;

public class Essentials implements AFKProvider
{
    private Object essentials;
    
    public Essentials() {
        this.essentials = Bukkit.getPluginManager().getPlugin("Essentials");
    }
    
    @Override
    public boolean isAFK(final TabPlayer p) throws Exception {
        final Object user = this.essentials.getClass().getMethod("getUser", Player.class).invoke(this.essentials, p.getPlayer());
        return (boolean)user.getClass().getMethod("isAfk", (Class<?>[])new Class[0]).invoke(user, new Object[0]);
    }
}
