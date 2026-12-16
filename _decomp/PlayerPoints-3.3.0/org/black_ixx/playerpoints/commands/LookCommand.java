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
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.util.PointsUtils;
import java.util.UUID;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class LookCommand extends BasePointsCommand
{
    public LookCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String target) {
        PointsUtils.getPlayerByName(target, player -> {
            final CommandSender sender = context.getSender();
            if (player == null) {
                this.localeManager.sendCommandMessage(sender, "unknown-player", StringPlaceholders.of("player", target));
            }
            else {
                final int amount = this.api.look(player.getFirst());
                this.localeManager.sendCommandMessage(sender, "command-look-success", StringPlaceholders.builder("player", player.getSecond()).add("amount", PointsUtils.formatPoints(amount)).add("currency", this.localeManager.getCurrencyName(amount)).build());
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("look").descriptionKey("command-look-description").permission("playerpoints.look").arguments(ArgumentsDefinition.builder().required("target", (ArgumentHandler<Object>)new StringSuggestingArgumentHandler(PointsUtils::getPlayerTabComplete)).build()).build();
    }
}
