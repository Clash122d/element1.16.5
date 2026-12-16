// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.commands;

import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementabilitycollector.ElementAbilityCollector;
import ru.elementcraft.elementabilitycollector.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementabilitycollector.command" })
@Route(name = "elementabilitycollector")
public class ElementAbilityCollectorCommand
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final ElementAbilityCollector elementAbilityCollector;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        this.elementAbilityCollector.reloadMenu();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Generated
    public ElementAbilityCollectorCommand(final ConfigurationProvider<Configuration> configurationProvider, final ElementAbilityCollector elementAbilityCollector) {
        this.configurationProvider = configurationProvider;
        this.elementAbilityCollector = elementAbilityCollector;
    }
}
