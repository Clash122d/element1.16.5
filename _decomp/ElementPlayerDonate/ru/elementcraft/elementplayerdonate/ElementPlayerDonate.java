// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementplayerdonate;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import ru.elementcraft.elementplayerdonate.commands.ElementPlayerDonateCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementplayerdonate.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementplayerdonate.config.ConfigurationWrapper;
import ru.elementcraft.elementplayerdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementPlayerDonate extends JavaPlugin
{
    private static ElementPlayerDonate instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    
    public void onEnable() {
        ElementPlayerDonate.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this, this.configurationProvider), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementPlayerDonateCommand(this.configurationProvider) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public static ElementPlayerDonate getInstance() {
        return ElementPlayerDonate.instance;
    }
}
