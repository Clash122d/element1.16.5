// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitPlayerArgument;
import org.bukkit.entity.Player;
import ru.elementcraft.elementquests.commands.ElementQuestsCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementquests.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementquests.config.ConfigurationWrapper;
import ru.elementcraft.elementquests.managers.MenuManager;
import ru.elementcraft.elementquests.managers.QuestsManager;
import ru.elementcraft.elementquests.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementQuests extends JavaPlugin
{
    private static ElementQuests instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private QuestsManager questsManager;
    private MenuManager menuManager;
    
    public void onEnable() {
        ElementQuests.instance = this;
        (this.configurationProvider = ConfigurationWrapper.create((Plugin)this)).get();
        (this.questsManager = new QuestsManager(this, this.configurationProvider)).load();
        (this.menuManager = new MenuManager(this, this.configurationProvider)).load();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.configurationProvider, this.questsManager), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementQuestsCommand(this.configurationProvider, this.questsManager, this.menuManager) }).argument((Class)Player.class, (OneArgument)new BukkitPlayerArgument(this.getServer(), (Object)((Configuration)this.configurationProvider.get()).getMessages().getPlayerNotFound())).resultHandler((Class)ComponentLike.class, (sender, invocation, value) -> sender.sendMessage(value)).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        if (this.questsManager != null) {
            this.questsManager.unload();
        }
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public QuestsManager getQuestsManager() {
        return this.questsManager;
    }
    
    @Generated
    public MenuManager getMenuManager() {
        return this.menuManager;
    }
    
    @Generated
    public static ElementQuests getInstance() {
        return ElementQuests.instance;
    }
}
