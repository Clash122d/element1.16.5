// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.commands;

import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementdailyrewards.ElementDailyRewards;
import ru.elementcraft.elementdailyrewards.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementdailyrewards.command" })
@Route(name = "elementdailyrewards")
public class ElementDailyRewardsCommand
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final ElementDailyRewards elementDailyRewards;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        this.elementDailyRewards.reloadMenu();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Generated
    public ElementDailyRewardsCommand(final ConfigurationProvider<Configuration> configurationProvider, final ElementDailyRewards elementDailyRewards) {
        this.configurationProvider = configurationProvider;
        this.elementDailyRewards = elementDailyRewards;
    }
}
