// 
// Decompiled by Procyon v0.6.0
// 

package ru.overwrite.wggf;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import ru.overwrite.wggf.listeners.PlayerListener;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class WorldGuardGriefFixPlugin extends JavaPlugin implements Listener
{
    private PlayerListener listener;
    
    public void onEnable() {
        this.saveDefaultConfig();
        this.listener = new PlayerListener(this);
        Bukkit.getPluginManager().registerEvents((Listener)this.listener, (Plugin)this);
        this.getCommand("wggf").setExecutor((CommandExecutor)this);
        new Metrics(this, 14247);
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!sender.hasPermission("wggf.command.reload")) {
            sender.sendMessage(this.color("&c\u0423 \u0432\u0430\u0441 \u043d\u0435\u0442 \u0440\u0430\u0437\u0440\u0435\u0448\u0435\u043d\u0438\u0439!"));
            return true;
        }
        if (args.length <= 0 || !args[0].equalsIgnoreCase("reload")) {
            sender.sendMessage(this.color("&f[&6WGGF&f] /wggf reload - \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c \u043a\u043e\u043d\u0444\u0438\u0433"));
            return true;
        }
        this.reloadConfig();
        this.listener.loadProtectedRegion(this.getConfig());
        sender.sendMessage(this.color("&f[&6WGGF&f] \u041a\u043e\u043d\u0444\u0438\u0433 \u0431\u044b\u043b \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d!"));
        return true;
    }
    
    private String color(final String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }
}
