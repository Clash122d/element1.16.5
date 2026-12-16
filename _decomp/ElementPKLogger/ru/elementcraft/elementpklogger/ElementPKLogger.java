// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import org.bukkit.event.Listener;
import ru.elementcraft.elementpklogger.listeners.AbilityListener;
import ru.elementcraft.elementpklogger.commands.ElementPKLoggerCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementpklogger.config.ConfigurationWrapper;
import ru.elementcraft.elementpklogger.managers.LoggerManager;
import ru.elementcraft.elementpklogger.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementPKLogger extends JavaPlugin
{
    private static ElementPKLogger instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private LoggerManager loggerManager;
    
    public void onEnable() {
        ElementPKLogger.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.loggerManager = new LoggerManager(this)).load();
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementPKLoggerCommand(this.configurationProvider) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getServer().getPluginManager().registerEvents((Listener)new AbilityListener(this.configurationProvider, this.loggerManager), (Plugin)this);
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.loggerManager.unload();
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public LoggerManager getLoggerManager() {
        return this.loggerManager;
    }
    
    @Generated
    public static ElementPKLogger getInstance() {
        return ElementPKLogger.instance;
    }
}
