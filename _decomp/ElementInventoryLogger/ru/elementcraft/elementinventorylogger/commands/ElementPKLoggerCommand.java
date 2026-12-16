// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementinventorylogger.commands;

import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementinventorylogger.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementinventorylogger.command" })
@Route(name = "elementinventorylogger")
public class ElementPKLoggerCommand
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Generated
    public ElementPKLoggerCommand(final ConfigurationProvider<Configuration> configurationProvider) {
        this.configurationProvider = configurationProvider;
    }
}
