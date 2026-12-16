// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import org.bukkit.Location;
import com.earth2me.essentials.User;
import com.earth2me.essentials.Essentials;
import org.bukkit.entity.Player;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class EssentialsHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "Essentials";
    private final Config config;
    
    public EssentialsHook(final DuelsPlugin plugin) {
        super(plugin, "Essentials");
        this.config = plugin.getConfiguration();
    }
    
    public void tryUnvanish(final Player player) {
        if (!this.config.isAutoUnvanish()) {
            return;
        }
        final Essentials plugin = (Essentials)this.getPlugin();
        final User user = plugin.getUser(player);
        if (user != null && user.isVanished()) {
            user.setVanished(false);
        }
    }
    
    public void setBackLocation(final Player player, final Location location) {
        if (!this.config.isSetBackLocation()) {
            return;
        }
        final Essentials plugin = (Essentials)this.getPlugin();
        final User user = plugin.getUser(player);
        if (user != null) {
            user.setLastLocation(location);
        }
    }
}
