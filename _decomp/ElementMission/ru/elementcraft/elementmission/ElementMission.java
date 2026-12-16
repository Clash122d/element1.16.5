// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitPlayerArgument;
import org.bukkit.entity.Player;
import ru.elementcraft.elementmission.commands.ElementMissionCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementmission.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementmission.managers.MenuManager;
import ru.elementcraft.elementmission.repository.MissionRepository;
import ru.elementcraft.elementmission.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementMission extends JavaPlugin
{
    private static ElementMission instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private MissionRepository missionRepository;
    private MenuManager menuManager;
    
    public static ElementMission getInstance() {
        return ElementMission.instance;
    }
    
    public void onEnable() {
        ElementMission.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.missionRepository = new MissionRepository(this.configurationProvider)).setup();
        this.reloadMenu();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.missionRepository), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementMissionCommand(this.configurationProvider, this.missionRepository, this) }).argument((Class)Player.class, (OneArgument)new BukkitPlayerArgument(this.getServer(), (Object)((Configuration)this.configurationProvider.get()).getMessages().getPlayerNotFound())).resultHandler((Class)ComponentLike.class, (sender, invocation, value) -> sender.sendMessage(value)).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.missionRepository.destroy();
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    public void reloadMenu() {
        (this.menuManager = new MenuManager(this, this.missionRepository, this.configurationProvider)).load();
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public MissionRepository getMissionRepository() {
        return this.missionRepository;
    }
    
    @Generated
    public MenuManager getMenuManager() {
        return this.menuManager;
    }
}
