// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.vulcan;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import me.frep.vulcan.api.check.Check;
import me.frep.vulcan.api.event.VulcanFlagEvent;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.Bukkit;
import me.frep.vulcan.api.VulcanAPI$Factory;
import org.bukkit.plugin.Plugin;
import java.util.function.Consumer;
import org.bukkit.entity.Player;
import dev.lone.itemsadder.Core.OtherPlugins.RetPar;
import org.bukkit.event.Listener;

public class VulcanHook implements Listener
{
    private final RetPar<Player, Boolean> isPlayerProtected;
    private final Consumer<String> msg;
    
    public static void register(final Plugin plugin, final RetPar<Player, Boolean> retPar, final Consumer<String> consumer) {
        new VulcanHook(plugin, retPar, consumer);
    }
    
    VulcanHook(final Plugin plugin, final RetPar<Player, Boolean> isPlayerProtected, final Consumer<String> msg) {
        this.isPlayerProtected = isPlayerProtected;
        this.msg = msg;
        try {
            if (VulcanAPI$Factory.getApi().getEnabledChecks().containsKey("BadPacketsV")) {
                Bukkit.getPluginManager().registerEvents((Listener)this, plugin);
                final FileConfiguration config = Bukkit.getPluginManager().getPlugin("Vulcan").getConfig();
                if (!config.getBoolean("settings.enable-api") && !config.getBoolean("enable-api")) {
                    msg.accept("Please set 'enable-api: true' in Vulcan anticheat config.yml in order to enable compatibility and run '/vulcan reload'.");
                }
            }
        }
        catch (final Throwable t) {
            msg.accept("Failed to check Vulcan anticheat compatibility");
            t.printStackTrace();
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    private void onVulcanFlag(final VulcanFlagEvent vulcanFlagEvent) {
        final Check check = vulcanFlagEvent.getCheck();
        if (check.getName().equals("badpackets") && check.getType() == 'v' && this.isPlayerProtected.call(vulcanFlagEvent.getPlayer())) {
            vulcanFlagEvent.setCancelled(true);
        }
    }
}
