// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.commands;

import lombok.Generated;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementdummy.managers.DummyManager;
import ru.elementcraft.elementdummy.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementdummy.command" })
@Route(name = "elementdummy")
public class ElementDummyCommand
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final DummyManager dummyManager;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        this.dummyManager.unload();
        this.dummyManager.load();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Route(name = "create")
    public final void create(final CommandSender sender) {
        if (sender instanceof final Player player) {
            try {
                this.dummyManager.createDummy(player.getLocation(), DummyManager.getCOMPONENT_SERIALIZER().serialize(((Configuration)this.configurationProvider.get()).getNpcName().asComponent()));
                player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDummyCreatedSuccessfully());
            }
            catch (final Exception e) {
                player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDummyCreationFailed());
            }
        }
    }
    
    @Route(name = "give")
    public final void give(final CommandSender sender, @Arg final Player target) {
        target.getInventory().addItem(new ItemStack[] { this.dummyManager.createDummyItem() });
    }
    
    @Generated
    public ElementDummyCommand(final ConfigurationProvider<Configuration> configurationProvider, final DummyManager dummyManager) {
        this.configurationProvider = configurationProvider;
        this.dummyManager = dummyManager;
    }
}
