// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.plugin.Plugin;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.Main;
import org.bukkit.Bukkit;
import org.bukkit.Location;

public interface sn
{
    void e(final Location p0, final int p1);
    
    void N(final Location p0);
    
    default sn pP() {
        sn sn = null;
        try {
            if (iY.Gd) {
                return new so();
            }
        }
        catch (final Throwable t) {
            ru.a("Failed to initialize built-in lights implementation.", t);
            return null;
        }
        try {
            if (iV.bt("ru.beykerykt.minecraft.lightapi.bukkit.api.extension.IBukkitExtension")) {
                sn = new sq();
            }
        }
        catch (final Throwable t2) {
            ru.a("Failed to initialize LightAPI.", t2);
        }
        try {
            if (iV.bt("ru.beykerykt.lightapi.chunks.ChunkInfo")) {
                if (iV.bt("ca.spottedleaf.starlight.light.StarLightEngine")) {
                    final Plugin plugin = Bukkit.getPluginManager().getPlugin("LightAPI");
                    if (plugin != null) {
                        ru.dU(plugin.getName() + " " + plugin.getDescription().getVersion() + " is not compatible with this Spigot version. Download this one: http://a.devs.beer/lightapi-new");
                        Bukkit.getPluginManager().disablePlugin(plugin);
                        return null;
                    }
                }
                else {
                    sn = new sp();
                }
            }
        }
        catch (final Throwable t3) {
            ru.a("Failed to initialize legacy LightAPI", t3);
        }
        if (sn == null && Main.AC) {
            ru.dT(ChatColor.YELLOW + "No compatible light implementation found. Please install one (based on your server version) to see blocks emitting light: https://a.devs.beer/lightapi-old or https://a.devs.beer/lightapi-new");
        }
        return sn;
    }
}
