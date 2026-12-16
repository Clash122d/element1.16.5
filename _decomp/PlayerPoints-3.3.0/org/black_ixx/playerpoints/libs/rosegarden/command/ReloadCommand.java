// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractLocaleManager;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.BaseRoseCommand;

public class ReloadCommand extends BaseRoseCommand
{
    private final CommandInfo commandInfo;
    
    public ReloadCommand(final RosePlugin rosePlugin, final CommandInfo commandInfo) {
        super(rosePlugin);
        this.commandInfo = commandInfo;
    }
    
    public ReloadCommand(final RosePlugin rosePlugin) {
        this(rosePlugin, CommandInfo.builder("reload").descriptionKey("command-reload-description").permission(rosePlugin.getName().toLowerCase() + ".reload").build());
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return this.commandInfo;
    }
    
    @RoseExecutable
    public void execute(final CommandContext context) {
        this.rosePlugin.reload();
        this.rosePlugin.getManager(AbstractLocaleManager.class).sendCommandMessage(context.getSender(), "command-reload-reloaded");
    }
}
