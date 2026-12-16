// 
// Decompiled by Procyon v0.6.0
// 

package it.cyberitaly.addslots;

import org.bukkit.permissions.Permission;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.ServerListPingEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener
{
    public void onLoad() {
        this.getConfig().addDefault("enabled", (Object)true);
        this.getConfig().addDefault("maxslots", (Object)30);
        this.getConfig().addDefault("FullMSG", (Object)"This server is FULL!");
        this.getConfig().options().copyDefaults(true);
        this.saveConfig();
        this.reloadConfig();
    }
    
    public void onEnable() {
        if (this.getConfig().getBoolean("enabled")) {
            Bukkit.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this);
            this.getLogger().info("#######################################################");
            this.getLogger().info("##                   AddSlots 1.0                    ##");
            this.getLogger().info("##                 By xMasterProxHD                  ##");
            this.getLogger().info("##                 Status: ENABLED                   ##");
            this.getLogger().info("#######################################################");
        }
    }
    
    public void onDisable() {
        this.getLogger().info("#######################################################");
        this.getLogger().info("##                   AddSlots 1.0                    ##");
        this.getLogger().info("##                 By xMasterProxHD                  ##");
        this.getLogger().info("##                 Status: DISABLED                  ##");
        this.getLogger().info("#######################################################");
        Bukkit.getPluginManager().disablePlugin((Plugin)this);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onServerListPing(final ServerListPingEvent event) {
        event.setMaxPlayers(this.getConfig().getInt("maxslots"));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerLogin(final PlayerLoginEvent event) {
        if (event.getResult() == PlayerLoginEvent.Result.KICK_FULL) {
            if (Bukkit.getOnlinePlayers().size() < this.getConfig().getInt("maxslots")) {
                event.allow();
            }
            else {
                if (event.getPlayer().hasPermission("addslots.full")) {
                    event.allow();
                    return;
                }
                event.disallow(PlayerLoginEvent.Result.KICK_OTHER, ChatColor.RED + this.getConfig().getString("FullMSG"));
            }
        }
        else if (event.getResult() == PlayerLoginEvent.Result.ALLOWED) {
            if (Bukkit.getOnlinePlayers().size() < this.getConfig().getInt("maxslots")) {
                event.allow();
            }
            else {
                if (event.getPlayer().hasPermission("addslots.full")) {
                    event.allow();
                    return;
                }
                event.disallow(PlayerLoginEvent.Result.KICK_OTHER, ChatColor.RED + this.getConfig().getString("FullMSG"));
            }
        }
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String commandLabel, final String[] args) {
        if (cmd.getName().equalsIgnoreCase("addslots")) {
            if (!sender.hasPermission(new Permission("addslots.admin"))) {
                sender.sendMessage(ChatColor.GOLD + "-----------------AddSlots-----------------");
                sender.sendMessage("");
                sender.sendMessage(ChatColor.RED + "You are not allowed to use this command!");
                sender.sendMessage(ChatColor.GOLD + "Plugin by xMasterProxHD");
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GOLD + "-------------------------------------------");
                return true;
            }
            if (args.length <= 0) {
                sender.sendMessage(ChatColor.GOLD + "------------AddSlots v1.0----------------");
                sender.sendMessage(ChatColor.GOLD + "by xMasterProxHD");
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GREEN + "/addslots help - Show all commands");
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GOLD + "------------------------------------------");
                return false;
            }
            if (args[0].equals("getconfig")) {
                sender.sendMessage(ChatColor.GOLD + "------------AddSlots v1.0----------------");
                sender.sendMessage("");
                if (this.getConfig().getBoolean("enabled")) {
                    sender.sendMessage(ChatColor.GOLD + "Enabled: " + ChatColor.GREEN + this.getConfig().getBoolean("enabled"));
                }
                else {
                    sender.sendMessage(ChatColor.GOLD + "Enabled: " + ChatColor.RED + this.getConfig().getBoolean("enabled"));
                }
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GOLD + "MaxSlots: " + ChatColor.GREEN + this.getConfig().getString("maxslots"));
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GOLD + "------------------------------------------");
                return true;
            }
            if (args[0].equals("help")) {
                sender.sendMessage(ChatColor.GOLD + "------------AddSlots v1.0----------------");
                sender.sendMessage(ChatColor.GOLD + "by xMasterProxHD");
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GREEN + "/addslots help - Show all commands");
                sender.sendMessage(ChatColor.GREEN + "/addslots getconfig - Get config of AddSlots");
                sender.sendMessage(ChatColor.GREEN + "/addslots set [x] - Set X max slots");
                sender.sendMessage(ChatColor.GREEN + "/addslots reload - Reload plugin");
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GOLD + "------------------------------------------");
                return true;
            }
            if (args[0].equals("set")) {
                if (args.length == 2) {
                    this.getConfig().set("maxslots", (Object)Integer.valueOf(args[1]));
                    this.saveConfig();
                    sender.sendMessage(ChatColor.GOLD + "[AddSlots] Slots set to: " + ChatColor.GREEN + args[1]);
                    this.getLogger().info("Slots set to " + args[1]);
                    return true;
                }
                sender.sendMessage(ChatColor.GOLD + "------------AddSlots v1.0----------------");
                sender.sendMessage(ChatColor.GOLD + "by xMasterProxHD");
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GREEN + "/addslots set X - Set X max slots");
                sender.sendMessage("");
                sender.sendMessage(ChatColor.GOLD + "------------------------------------------");
                return false;
            }
            else if (args[0].equals("reload")) {
                this.reloadConfig();
                sender.sendMessage(ChatColor.GOLD + "[AddSlots] " + ChatColor.GREEN + "Config reloaded!");
                return true;
            }
        }
        return false;
    }
}
