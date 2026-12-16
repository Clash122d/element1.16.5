// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.models.Tuple;
import org.black_ixx.playerpoints.libs.rosegarden.command.argument.ArgumentHandlers;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;
import org.black_ixx.playerpoints.commands.arguments.StringSuggestingArgumentHandler;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class GiveCommand extends BasePointsCommand
{
    public GiveCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String target, final Integer amount, final String silentFlag) {
        PointsUtils.getPlayerByName(target, player -> {
            final CommandSender sender = context.getSender();
            if (player == null) {
                this.localeManager.sendCommandMessage(sender, "unknown-player", StringPlaceholders.of("player", target));
            }
            else if (amount <= 0) {
                this.localeManager.sendCommandMessage(sender, "invalid-amount");
            }
            else if (this.api.give(player.getFirst(), amount) && silentFlag == null) {
                final Player onlinePlayer = Bukkit.getPlayer((UUID)player.getFirst());
                if (onlinePlayer != null) {
                    this.localeManager.sendCommandMessage((CommandSender)onlinePlayer, "command-give-received", StringPlaceholders.builder("amount", PointsUtils.formatPoints(amount)).add("currency", this.localeManager.getCurrencyName(amount)).build());
                }
                this.localeManager.sendCommandMessage(sender, "command-give-success", StringPlaceholders.builder("amount", PointsUtils.formatPoints(amount)).add("currency", this.localeManager.getCurrencyName(amount)).add("player", player.getSecond()).build());
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("give").descriptionKey("command-give-description").permission("playerpoints.give").arguments(ArgumentsDefinition.builder().required("target", (ArgumentHandler<Object>)new StringSuggestingArgumentHandler(PointsUtils::getPlayerTabComplete)).required("amount", ArgumentHandlers.INTEGER).optional("-s", (ArgumentHandler<Object>)ArgumentHandlers.forValues((Class<T>)String.class, "-s")).build()).build();
    }
}
