// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.manager.LocaleManager;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class VersionCommand extends BasePointsCommand
{
    public VersionCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context) {
        final CommandSender sender = context.getSender();
        final LocaleManager localeManager = this.rosePlugin.getManager(LocaleManager.class);
        final String baseColor = localeManager.getLocaleMessage("base-command-color");
        localeManager.sendCustomMessage(sender, baseColor + "Running <g:#E8A230:#ECD32D>PlayerPoints" + baseColor + " v" + this.rosePlugin.getDescription().getVersion());
        localeManager.sendCustomMessage(sender, baseColor + "Plugin created by: <g:#41E0F0:#FF8DCE>" + this.rosePlugin.getDescription().getAuthors().get(0) + baseColor + " & <g:#969696:#5C5C5C>" + this.rosePlugin.getDescription().getAuthors().get(1));
        localeManager.sendSimpleMessage(sender, "base-command-help");
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("version").descriptionKey("command-version-description").permission("playerpoints.version").build();
    }
}
