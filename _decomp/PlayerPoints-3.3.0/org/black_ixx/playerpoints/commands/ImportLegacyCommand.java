// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands;

import org.black_ixx.playerpoints.libs.rosegarden.command.argument.ArgumentHandlers;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.libs.rosegarden.database.MySQLConnector;
import org.black_ixx.playerpoints.manager.DataManager;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.PlayerPoints;

public class ImportLegacyCommand extends BasePointsCommand
{
    public ImportLegacyCommand(final PlayerPoints playerPoints) {
        super(playerPoints);
    }
    
    @RoseExecutable
    public void execute(final CommandContext context, final String tableName) {
        final CommandSender sender = context.getSender();
        final DataManager dataManager = this.rosePlugin.getManager(DataManager.class);
        if (!(dataManager.getDatabaseConnector() instanceof MySQLConnector)) {
            this.localeManager.sendCommandMessage(sender, "command-importlegacy-only-mysql");
            return;
        }
        this.rosePlugin.getScheduler().runTaskAsync(() -> {
            if (dataManager.importLegacyTable(tableName)) {
                this.localeManager.sendCommandMessage(sender, "command-importlegacy-success", StringPlaceholders.of("table", tableName));
            }
            else {
                this.localeManager.sendCommandMessage(sender, "command-importlegacy-failure", StringPlaceholders.of("table", tableName));
            }
        });
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("importlegacy").descriptionKey("command-importlegacy-description").permission("playerpoints.importlegacy").arguments(ArgumentsDefinition.builder().required("tableName", ArgumentHandlers.STRING).build()).build();
    }
}
