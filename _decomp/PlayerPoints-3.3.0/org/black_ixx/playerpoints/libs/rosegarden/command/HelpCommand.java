// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import java.util.Iterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentsDefinition;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.bukkit.permissions.Permissible;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.RoseCommand;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractLocaleManager;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.BaseRoseCommand;

public class HelpCommand extends BaseRoseCommand
{
    protected final BaseRoseCommand parent;
    private final CommandInfo commandInfo;
    private final boolean showCommandArgs;
    
    public HelpCommand(final RosePlugin rosePlugin, final BaseRoseCommand parent, final CommandInfo commandInfo, final boolean showCommandArgs) {
        super(rosePlugin);
        this.parent = parent;
        this.commandInfo = commandInfo;
        this.showCommandArgs = showCommandArgs;
    }
    
    public HelpCommand(final RosePlugin rosePlugin, final BaseRoseCommand parent, final CommandInfo commandInfo) {
        this(rosePlugin, parent, commandInfo, true);
    }
    
    public HelpCommand(final RosePlugin rosePlugin, final BaseRoseCommand parent, final boolean showCommandArgs) {
        this(rosePlugin, parent, CommandInfo.builder("help").descriptionKey("command-help-description").build(), showCommandArgs);
    }
    
    public HelpCommand(final RosePlugin rosePlugin, final BaseRoseCommand parent) {
        this(rosePlugin, parent, true);
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return this.commandInfo;
    }
    
    @RoseExecutable
    public void execute(final CommandContext context) {
        final AbstractLocaleManager localeManager = this.rosePlugin.getManager(AbstractLocaleManager.class);
        final ArgumentsDefinition argumentsDefinition = this.parent.getCommandArguments();
        if (argumentsDefinition.size() != 1) {
            throw new IllegalStateException("Help command parent must have exactly 1 argument.");
        }
        final Argument argument = argumentsDefinition.get(0);
        if (!(argument instanceof Argument.SubCommandArgument)) {
            throw new IllegalStateException("Help command parent must have a subcommand argument.");
        }
        final Argument.SubCommandArgument subCommandArgument = (Argument.SubCommandArgument)argument;
        localeManager.sendCommandMessage(context.getSender(), "command-help-title");
        for (final RoseCommand command : subCommandArgument.subCommands()) {
            final String descriptionKey = command.getDescriptionKey();
            if (command.canUse((Permissible)context.getSender())) {
                if (descriptionKey == null) {
                    continue;
                }
                final StringPlaceholders stringPlaceholders = StringPlaceholders.of("cmd", context.getCommandLabel().toLowerCase(), "subcmd", command.getName().toLowerCase(), "args", command.getParametersString(context), "desc", localeManager.getLocaleMessage(descriptionKey));
                localeManager.sendSimpleCommandMessage(context.getSender(), "command-help-list-description" + ((command.getCommandArguments().size() == 0 || !this.showCommandArgs) ? "-no-args" : ""), stringPlaceholders);
            }
        }
        this.sendCustomHelpMessage(context);
    }
    
    protected void sendCustomHelpMessage(final CommandContext context) {
    }
}
