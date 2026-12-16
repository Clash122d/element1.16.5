// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.settings;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.entity.Player;
import fr.k0bus.creativemanager_libs.k0buscore.config.Configuration;

public class UserData extends Configuration
{
    public UserData(final Player p, final JavaPlugin instance) {
        super(p.getUniqueId() + ".yml", instance, "data");
    }
}
