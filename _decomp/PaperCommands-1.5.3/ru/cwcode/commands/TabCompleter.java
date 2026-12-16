// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import java.util.Iterator;
import ru.cwcode.cwutils.text.StringUtils;
import java.util.Collection;
import ru.cwcode.commands.preconditions.PreconditionRequirements;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.commands.api.Sender;

public abstract class TabCompleter
{
    private final Command command;
    private int maxLinesPerCompletions;
    
    public TabCompleter(final Command command) {
        this.maxLinesPerCompletions = 64;
        this.command = command;
    }
    
    public void setMaxCompletionsEntries(final int maxLinesPerCompletions) {
        this.maxLinesPerCompletions = maxLinesPerCompletions;
    }
    
    public List<String> onTabComplete(@NotNull final Sender sender, String[] args) {
        final List<String> complete = new ArrayList<String>();
        final CommandParser.Result parseResult = CommandParser.parse(this.command, sender, args);
        final Command foundedCommand = parseResult.getCommand();
        final int deep = parseResult.getDeep();
        if (args.length > deep) {
            args = Arrays.copyOfRange(args, deep, args.length);
            final List<String> arguments = Arrays.asList(args);
            if (arguments.size() == 1) {
                for (final Command cmd : foundedCommand.getSubcommandsFor(sender, PreconditionRequirements.CAN_PERFORM_AND_CAN_SEE)) {
                    complete.add(cmd.name);
                    complete.addAll(cmd.aliases);
                }
            }
            for (final ArgumentSet set : foundedCommand.getArgumentSetsFor(sender, PreconditionRequirements.CAN_PERFORM_AND_CAN_SEE)) {
                complete.addAll(set.getCompletesFor(arguments, sender));
            }
            final List<String> suggestions = StringUtils.getSuggestions(complete, arguments.get(arguments.size() - 1), this.maxLinesPerCompletions);
            return suggestions;
        }
        return complete;
    }
}
