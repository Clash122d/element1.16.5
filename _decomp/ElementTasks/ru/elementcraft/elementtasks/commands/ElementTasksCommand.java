// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.commands;

import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementtasks.managers.MenuManager;
import ru.elementcraft.elementtasks.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementtasks.command" })
@Route(name = "elementtasks")
public class ElementTasksCommand
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final MenuManager menuManager;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        this.menuManager.load();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Generated
    public ElementTasksCommand(final ConfigurationProvider<Configuration> configurationProvider, final MenuManager menuManager) {
        this.configurationProvider = configurationProvider;
        this.menuManager = menuManager;
    }
}
