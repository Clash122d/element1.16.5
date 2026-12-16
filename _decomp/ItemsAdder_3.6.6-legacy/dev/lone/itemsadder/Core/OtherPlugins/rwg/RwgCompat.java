// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.rwg;

import net.sourcewriters.spigot.rwg.legacy.api.compatibility.AddonInitializationException;
import org.bukkit.plugin.Plugin;
import ia.m.ru;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import net.sourcewriters.spigot.rwg.legacy.api.RealisticWorldGenerator;
import dev.lone.itemsadder.Main;

public final class RwgCompat
{
    private final Main plugin;
    private RealisticWorldGenerator api;
    private static RwgCompat instance;
    
    public RwgCompat() {
        this.plugin = Main.iU();
    }
    
    public static RwgCompat inst() {
        if (RwgCompat.instance == null) {
            RwgCompat.instance = new RwgCompat();
        }
        return RwgCompat.instance;
    }
    
    public boolean enable() {
        final Plugin plugin = Bukkit.getPluginManager().getPlugin("Realistic_World");
        if (plugin == null) {
            return false;
        }
        final String[] split = plugin.getDescription().getVersion().split("\\.", 3);
        if (split.length < 2) {
            return false;
        }
        try {
            final int int1 = Integer.parseInt(split[0]);
            final int int2 = Integer.parseInt(split[1]);
            if (int1 < 4 || (int1 == 4 && int2 < 30)) {
                return false;
            }
        }
        catch (final NumberFormatException ex) {
            return false;
        }
        try {
            this.api = RealisticWorldGenerator.get();
            ru.dT(ChatColor.AQUA + "Enabled RealisticWorldGenerator compatibility.");
            return this.api.getCompatibilityManager().register((Plugin)this.plugin, (Class)RwgAddon.class, this.plugin.getName());
        }
        catch (final AddonInitializationException ex2) {
            this.plugin.getLogger().warning("Failed to install RealisticWorldGenerator addon");
            ex2.printStackTrace();
            return false;
        }
    }
    
    public RealisticWorldGenerator getApi() {
        return this.api;
    }
}
