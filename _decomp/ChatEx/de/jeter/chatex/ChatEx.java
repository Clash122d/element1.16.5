// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex;

import org.bukkit.event.HandlerList;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.jeter.chatex.utils.RGBColors;
import de.jeter.chatex.utils.ChatLogger;
import de.jeter.chatex.plugins.PluginManager;
import de.jeter.chatex.utils.Locales;
import de.jeter.chatex.utils.Config;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatEx extends JavaPlugin
{
    private static ChatEx INSTANCE;
    
    public void onEnable() {
        ChatEx.INSTANCE = this;
        Config.load();
        Locales.load();
        PluginManager.load();
        ChatLogger.load();
        RGBColors.load();
        this.getServer().getPluginManager().registerEvents((Listener)new ChatListener(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(), (Plugin)this);
        this.getCommand("chatex").setExecutor((CommandExecutor)new CommandHandler());
        ChannelHandler.load();
        this.getLogger().info("Is now enabled!");
    }
    
    public void onDisable() {
        ChatLogger.close();
        HandlerList.unregisterAll((Plugin)this);
        this.getServer().getScheduler().cancelTasks((Plugin)this);
        this.getLogger().info("Is now disabled!");
    }
    
    public static ChatEx getInstance() {
        return ChatEx.INSTANCE;
    }
}
