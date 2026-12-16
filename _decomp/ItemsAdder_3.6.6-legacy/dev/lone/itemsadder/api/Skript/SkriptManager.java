// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Skript;

import ia.m.ru;
import org.bukkit.ChatColor;
import java.io.IOException;
import ch.njol.skript.Skript;
import org.bukkit.plugin.java.JavaPlugin;
import ch.njol.skript.SkriptAddon;

public class SkriptManager
{
    private static SkriptAddon addon;
    
    public void init(final JavaPlugin javaPlugin) {
        try {
            SkriptManager.addon = Skript.registerAddon(javaPlugin);
            try {
                SkriptManager.addon.loadClasses("dev.lone.itemsadder.api.Skript.implementation", new String[] { "expressions" });
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
            ru.dT(ChatColor.AQUA + "Registered Skript API");
        }
        catch (final Exception ex2) {
            ru.dT(ChatColor.YELLOW + ex2.getMessage());
        }
    }
    
    public SkriptAddon getAddonInstance() {
        return SkriptManager.addon;
    }
}
