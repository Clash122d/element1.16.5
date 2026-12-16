// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import ru.elementcraft.elementtasks.commands.TasksCommand;
import ru.elementcraft.elementtasks.commands.ElementTasksCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementtasks.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementtasks.config.ConfigurationWrapper;
import ru.elementcraft.elementtasks.managers.MenuManager;
import ru.elementcraft.elementtasks.managers.TasksManager;
import ru.elementcraft.elementtasks.repository.TasksRepository;
import ru.elementcraft.elementtasks.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementTasks extends JavaPlugin
{
    private static ElementTasks instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private TasksRepository tasksRepository;
    private TasksManager tasksManager;
    private MenuManager menuManager;
    
    public void onEnable() {
        ElementTasks.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.tasksRepository = new TasksRepository(this)).setup();
        (this.tasksManager = new TasksManager(this, this.tasksRepository, this.configurationProvider)).load();
        (this.menuManager = new MenuManager(this, this.configurationProvider, this.tasksRepository)).load();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.configurationProvider, this.tasksRepository, this.tasksManager), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementTasksCommand(this.configurationProvider, this.menuManager), new TasksCommand(this.tasksRepository) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        if (this.tasksManager != null) {
            this.tasksManager.unload();
        }
        if (this.tasksRepository != null) {
            this.tasksRepository.destroy();
        }
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public TasksRepository getTasksRepository() {
        return this.tasksRepository;
    }
    
    @Generated
    public TasksManager getTasksManager() {
        return this.tasksManager;
    }
    
    @Generated
    public MenuManager getMenuManager() {
        return this.menuManager;
    }
    
    @Generated
    public static ElementTasks getInstance() {
        return ElementTasks.instance;
    }
}
