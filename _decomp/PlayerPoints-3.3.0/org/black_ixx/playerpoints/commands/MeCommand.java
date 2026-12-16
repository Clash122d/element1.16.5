// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.bukkit.entity.Player;
import org.black_ixx.playerpoints.manager.LocaleManager;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class MeCommand extends BasePointsCommand
{
    public MeCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context) {
        final CommandSender sender = context.getSender();
        final LocaleManager localeManager = this.rosePlugin.getManager(LocaleManager.class);
        final int amount = this.api.look(((Player)sender).getUniqueId());
        localeManager.sendCommandMessage(sender, "command-me-success", StringPlaceholders.builder("amount", PointsUtils.formatPoints(amount)).add("currency", localeManager.getCurrencyName(amount)).build());
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("me").descriptionKey("command-me-description").permission("playerpoints.me").playerOnly().build();
    }
}
