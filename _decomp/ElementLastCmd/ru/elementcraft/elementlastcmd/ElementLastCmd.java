// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd;

import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import ru.elementcraft.elementlastcmd.commands.ElementLastCmdCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementlastcmd.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementlastcmd.config.ConfigurationWrapper;
import ru.elementcraft.elementlastcmd.managers.LastCommandManager;
import ru.elementcraft.elementlastcmd.repository.LastCommandRepository;
import ru.elementcraft.elementlastcmd.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementLastCmd extends JavaPlugin
{
    private static ElementLastCmd instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private LastCommandRepository lastCommandRepository;
    private LastCommandManager lastCommandManager;
    
    public void onEnable() {
        ElementLastCmd.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.lastCommandRepository = new LastCommandRepository(this.configurationProvider)).setup();
        this.lastCommandManager = new LastCommandManager(this, this.lastCommandRepository);
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.lastCommandManager, this.lastCommandRepository), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementLastCmdCommand(this, this.configurationProvider, this.lastCommandRepository, this.lastCommandManager) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((Component)Component.text("\u0423 \u0432\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432.", (TextColor)NamedTextColor.RED))).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.lastCommandRepository.destroy();
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public LastCommandRepository getLastCommandRepository() {
        return this.lastCommandRepository;
    }
    
    @Generated
    public LastCommandManager getLastCommandManager() {
        return this.lastCommandManager;
    }
    
    @Generated
    public static ElementLastCmd getInstance() {
        return ElementLastCmd.instance;
    }
}
