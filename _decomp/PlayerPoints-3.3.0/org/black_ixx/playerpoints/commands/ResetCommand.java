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

public class ResetCommand extends BasePointsCommand
{
    public ResetCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String target) {
        PointsUtils.getPlayerByName(target, player -> {
            final CommandSender sender = context.getSender();
            if (player == null) {
                this.localeManager.sendCommandMessage(sender, "unknown-player", StringPlaceholders.of("player", target));
            }
            else if (this.api.reset(player.getFirst())) {
                this.localeManager.sendCommandMessage(sender, "command-reset-success", StringPlaceholders.builder("player", player.getSecond()).add("currency", this.localeManager.getCurrencyName(0)).build());
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("reset").descriptionKey("command-reset-description").permission("playerpoints.reset").arguments(ArgumentsDefinition.builder().required("target", (ArgumentHandler<Object>)new StringSuggestingArgumentHandler(PointsUtils::getPlayerTabComplete)).build()).build();
    }
}
