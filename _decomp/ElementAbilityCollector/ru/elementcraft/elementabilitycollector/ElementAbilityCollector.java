// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import ru.elementcraft.elementabilitycollector.commands.ElementAbilityCollectorCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementabilitycollector.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementabilitycollector.managers.MenuManager;
import ru.elementcraft.elementabilitycollector.repository.CollectorRepository;
import ru.elementcraft.elementabilitycollector.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementAbilityCollector extends JavaPlugin
{
    private static ElementAbilityCollector instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private CollectorRepository collectorRepository;
    private MenuManager menuManager;
    
    public void onEnable() {
        ElementAbilityCollector.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.collectorRepository = new CollectorRepository(this.configurationProvider)).setup();
        this.reloadMenu();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.collectorRepository), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementAbilityCollectorCommand(this.configurationProvider, this) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.collectorRepository.destroy();
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    public void reloadMenu() {
        (this.menuManager = new MenuManager(this, this.collectorRepository, this.configurationProvider)).load();
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public CollectorRepository getCollectorRepository() {
        return this.collectorRepository;
    }
    
    @Generated
    public MenuManager getMenuManager() {
        return this.menuManager;
    }
    
    @Generated
    public static ElementAbilityCollector getInstance() {
        return ElementAbilityCollector.instance;
    }
}
