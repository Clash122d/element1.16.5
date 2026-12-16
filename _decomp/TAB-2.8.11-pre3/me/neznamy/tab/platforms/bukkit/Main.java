// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit;

import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import me.neznamy.tab.shared.packets.PacketBuilder;
import me.neznamy.tab.shared.Platform;
import me.neznamy.tab.shared.TAB;
import org.bukkit.plugin.Plugin;
import me.neznamy.tab.platforms.bukkit.nms.NMSHook;
import me.neznamy.tab.shared.ProtocolVersion;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin
{
    public void onEnable() {
        ProtocolVersion.SERVER_VERSION = ProtocolVersion.fromFriendlyName(Bukkit.getBukkitVersion().split("-")[0]);
        Bukkit.getConsoleSender().sendMessage("§7[TAB] Server version: " + Bukkit.getBukkitVersion().split("-")[0] + " (" + Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3] + ")");
        if (!NMSHook.isVersionSupported()) {
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        TAB.setInstance(new TAB(new BukkitPlatform(this, NMSHook.nms), new BukkitPacketBuilder(NMSHook.nms)));
        Bukkit.getPluginManager().registerEvents((Listener)new BukkitEventListener(), (Plugin)this);
        Bukkit.getPluginCommand("tab").setExecutor((sender, c, cmd, args) -> {
            if (TAB.getInstance().isDisabled()) {
                for (final String message : TAB.getInstance().disabledCommand.execute(args, sender.hasPermission("tab.reload"), sender.hasPermission("tab.admin"))) {
                    sender.sendMessage(TAB.getInstance().getPlaceholderManager().color(message));
                }
            }
            else {
                TAB.getInstance().command.execute((sender instanceof Player) ? TAB.getInstance().getPlayer(((Player)sender).getUniqueId()) : null, args);
            }
            return false;
        });
        Bukkit.getPluginCommand("tab").setTabCompleter((sender, c, cmd, args) -> TAB.getInstance().command.complete((sender instanceof Player) ? TAB.getInstance().getPlayer(((Player)sender).getUniqueId()) : null, args));
        TAB.getInstance().load();
        new BukkitMetrics(this);
    }
    
    public void onDisable() {
        TAB.getInstance().unload();
    }
}
