// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.commands;

import lombok.Generated;
import java.util.Map;
import ru.elementcraft.elementgift.ElementGift;
import ru.elementcraft.elementgift.menu.GiftInventorySession;
import ru.elementcraft.commons.__libraries__.litecommands.argument.option.Opt;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementgift.managers.MenuManager;
import ru.elementcraft.elementgift.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementgift.command" })
@Route(name = "elementgift")
public class ElementGiftCommand
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final MenuManager menuManager;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        this.menuManager.load();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Route(name = "give")
    public final void give(final CommandSender sender, @Arg final Player target, @Arg final String menu, @Opt final Option<String> first, @Opt final Option<String> second) {
        final Map<String, Integer> parsedFirst = this.parseArguments(first);
        final Map<String, Integer> parsedSecond = this.parseArguments(second);
        Integer elements = parsedFirst.get("elements");
        if (elements == null) {
            elements = parsedSecond.get("elements");
        }
        Integer shulkers = parsedFirst.get("shulkers");
        if (shulkers == null) {
            shulkers = parsedSecond.get("shulkers");
        }
        if (elements == null && shulkers == null) {
            sender.sendMessage("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043f\u0430\u0440\u0441\u0438\u0442\u044c \u043f\u0430\u0440\u0430\u043c\u0435\u0442\u0440\u044b.");
            return;
        }
        final GiftInventorySession giftInventorySession = new GiftInventorySession(menu, (elements != null) ? elements : 0, (shulkers != null) ? shulkers : 0);
        ElementGift.getInstance().getGiftManager().giveGift(target, giftInventorySession);
    }
    
    private Map<String, Integer> parseArguments(final Option<String> argument) {
        if (argument.isEmpty()) {
            return Map.of();
        }
        final String value = (String)argument.get();
        final String[] args = value.split(":");
        if (args.length != 2) {
            return Map.of();
        }
        if (args[0].equalsIgnoreCase("elements")) {
            try {
                return Map.of("elements", Integer.parseInt(args[1]));
            }
            catch (final Exception ex) {
                return Map.of();
            }
        }
        if (args[0].equalsIgnoreCase("shulkers")) {
            try {
                return Map.of("shulkers", Integer.parseInt(args[1]));
            }
            catch (final Exception ex2) {}
        }
        return Map.of();
    }
    
    @Generated
    public ElementGiftCommand(final ConfigurationProvider<Configuration> configurationProvider, final MenuManager menuManager) {
        this.configurationProvider = configurationProvider;
        this.menuManager = menuManager;
    }
}
