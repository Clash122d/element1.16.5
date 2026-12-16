// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.listener;

import org.bukkit.plugin.Plugin;
import java.util.UUID;
import com.jedk1.jedcore.util.UpdateChecker;
import org.bukkit.ChatColor;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.command.PKCommand;
import java.util.Arrays;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import com.jedk1.jedcore.event.PKCommandEvent;
import com.jedk1.jedcore.JedCore;
import org.bukkit.event.Listener;

public class CommandListener implements Listener
{
    JedCore plugin;
    String[] cmdaliases;
    String[] developers;
    PKCommandEvent.CommandType[] types;
    
    public CommandListener(final JedCore plugin) {
        this.cmdaliases = new String[] { "/bending", "/bend", "/b", "/pk", "/projectkorra", "/korra", "/mtla", "/tla" };
        this.developers = new String[] { "4eb6315e-9dd1-49f7-b582-c1170e497ab0", "d57565a5-e6b0-44e3-a026-979d5de10c4d" };
        this.types = new PKCommandEvent.CommandType[] { PKCommandEvent.CommandType.ADD, PKCommandEvent.CommandType.BIND, PKCommandEvent.CommandType.CHOOSE, PKCommandEvent.CommandType.CLEAR, PKCommandEvent.CommandType.PRESET, PKCommandEvent.CommandType.REMOVE };
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerCommand(final PlayerCommandPreprocessEvent event) {
        final String cmd = event.getMessage().toLowerCase();
        final String[] args = cmd.split("\\s+");
        if (Arrays.asList(this.cmdaliases).contains(args[0]) && args.length >= 2) {
            PKCommandEvent new_event = new PKCommandEvent(event.getPlayer(), args, null);
            for (final PKCommand command : PKCommand.instances.values()) {
                if (Arrays.asList(command.getAliases()).contains(args[1].toLowerCase())) {
                    new_event = new PKCommandEvent(event.getPlayer(), args, PKCommandEvent.CommandType.getType(command.getName()));
                }
            }
            Bukkit.getServer().getPluginManager().callEvent((Event)new_event);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPKCommand(final PKCommandEvent event) {
        new BukkitRunnable() {
            public void run() {
                if (event.getType() != null) {
                    if (event.getType().equals(PKCommandEvent.CommandType.WHO) && event.getSender().hasPermission("bending.command.who")) {
                        if (event.getArgs().length == 3 && Bukkit.getPlayer(event.getArgs()[2]) != null) {
                            final UUID uuid = Bukkit.getPlayer(event.getArgs()[2]).getUniqueId();
                            if (Arrays.asList(CommandListener.this.developers).contains(uuid.toString())) {
                                event.getSender().sendMessage(String.valueOf(ChatColor.DARK_AQUA) + "JedCore Developer");
                            }
                        }
                        return;
                    }
                    if (event.getType().equals(PKCommandEvent.CommandType.VERSION) && event.getSender().hasPermission("bending.command.version")) {
                        event.getSender().sendMessage(String.valueOf(ChatColor.GRAY) + "Running JedCore Build: " + String.valueOf(ChatColor.RED) + JedCore.plugin.getDescription().getVersion());
                        event.getSender().sendMessage(String.valueOf(ChatColor.GRAY) + "Developed by: " + String.valueOf(ChatColor.RED) + JedCore.plugin.getDescription().getAuthors().toString().replace("[", "").replace("]", ""));
                        event.getSender().sendMessage(String.valueOf(ChatColor.GRAY) + "Modified by: " + String.valueOf(ChatColor.RED) + "plushmonkey");
                        event.getSender().sendMessage(String.valueOf(ChatColor.GRAY) + "URL: " + String.valueOf(ChatColor.RED) + String.valueOf(ChatColor.ITALIC) + UpdateChecker.downloadURL);
                    }
                }
            }
        }.runTaskLater((Plugin)JedCore.plugin, 1L);
    }
}
