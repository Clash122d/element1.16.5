// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.models.Tuple;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;
import org.black_ixx.playerpoints.commands.arguments.StringSuggestingArgumentHandler;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class BroadcastCommand extends BasePointsCommand
{
    public BroadcastCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String target) {
        PointsUtils.getPlayerByName(target, player -> {
            if (player == null) {
                this.localeManager.sendCommandMessage(context.getSender(), "unknown-player", StringPlaceholders.of("player", target));
            }
            else {
                final int points = this.api.look(player.getFirst());
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Player onlinePlayer = iterator.next();
                    this.localeManager.sendCommandMessage((CommandSender)onlinePlayer, "command-broadcast-message", StringPlaceholders.builder("player", player.getSecond()).add("amount", PointsUtils.formatPoints(points)).add("currency", this.localeManager.getCurrencyName(points)).build());
                }
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("broadcast").descriptionKey("command-broadcast-description").permission("playerpoints.broadcast").arguments(ArgumentsDefinition.builder().required("target", (ArgumentHandler<Object>)new StringSuggestingArgumentHandler(PointsUtils::getPlayerTabComplete)).build()).build();
    }
}
