// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementinventorylogger;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import org.bukkit.event.Listener;
import ru.elementcraft.elementinventorylogger.listeners.PlayerListener;
import ru.elementcraft.elementinventorylogger.commands.ElementPKLoggerCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.elementpklogger.LoggerException;
import java.util.logging.Level;
import ru.elementcraft.elementpklogger.ElementPKLogger;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementinventorylogger.config.ConfigurationWrapper;
import ru.elementcraft.elementpklogger.SimpleLogger;
import ru.elementcraft.elementinventorylogger.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementInventoryLogger extends JavaPlugin
{
    private static ElementInventoryLogger instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private SimpleLogger simpleLogger;
    
    public void onEnable() {
        ElementInventoryLogger.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        try {
            this.simpleLogger = ElementPKLogger.getInstance().getLoggerManager().registerLogger(this.getLogger(), this.getDataFolder());
        }
        catch (final LoggerException e) {
            this.getLogger().log(Level.SEVERE, "Failed to register logger", (Throwable)e);
        }
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementPKLoggerCommand(this.configurationProvider) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.configurationProvider, this.simpleLogger), (Plugin)this);
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        try {
            ElementPKLogger.getInstance().getLoggerManager().unregisterLogger(this.simpleLogger);
        }
        catch (final LoggerException e) {
            this.getLogger().log(Level.SEVERE, "Failed to unregister logger", (Throwable)e);
        }
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public SimpleLogger getSimpleLogger() {
        return this.simpleLogger;
    }
    
    @Generated
    public static ElementInventoryLogger getInstance() {
        return ElementInventoryLogger.instance;
    }
}
