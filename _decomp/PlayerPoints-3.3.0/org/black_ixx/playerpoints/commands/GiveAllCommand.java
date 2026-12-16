// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;
import org.black_ixx.playerpoints.libs.rosegarden.command.argument.ArgumentHandlers;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.util.List;
import org.black_ixx.playerpoints.manager.DataManager;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class GiveAllCommand extends BasePointsCommand
{
    public GiveAllCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final Integer amount, final String includeOffline, final String silentFlag) {
        this.rosePlugin.getScheduler().runTaskAsync(() -> {
            if (includeOffline != null) {
                this.rosePlugin.getManager(DataManager.class).offsetAllPoints(amount);
            }
            else {
                final List<UUID> playerIds = Bukkit.getOnlinePlayers().stream().map((Function<? super Object, ?>)OfflinePlayer::getUniqueId).collect((Collector<? super Object, ?, List<UUID>>)Collectors.toList());
                this.api.giveAll(playerIds, amount);
            }
            final CommandSender sender = context.getSender();
            if (silentFlag == null) {
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Player player = iterator.next();
                    this.localeManager.sendCommandMessage((CommandSender)player, "command-give-received", StringPlaceholders.builder("amount", PointsUtils.formatPoints(amount)).add("currency", this.localeManager.getCurrencyName(amount)).build());
                }
                this.localeManager.sendCommandMessage(sender, "command-giveall-success", StringPlaceholders.builder("amount", PointsUtils.formatPoints(amount)).add("currency", this.localeManager.getCurrencyName(amount)).build());
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("giveall").descriptionKey("command-giveall-description").permission("playerpoints.giveall").arguments(ArgumentsDefinition.builder().required("amount", ArgumentHandlers.INTEGER).optional("*", (ArgumentHandler<Object>)ArgumentHandlers.forValues((Class<T>)String.class, "*")).optional("-s", (ArgumentHandler<Object>)ArgumentHandlers.forValues((Class<T>)String.class, "-s")).build()).build();
    }
}
