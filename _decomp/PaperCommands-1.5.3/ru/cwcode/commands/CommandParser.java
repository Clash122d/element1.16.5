// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.commands.api.Sender;

public abstract class CommandParser
{
    final Command node;
    
    public CommandParser(final Command command) {
        this.node = command;
    }
    
    public boolean onCommandExecute(@NotNull final Sender sender, final String label, String[] args) {
        final Result parseResult = parse(this.node, sender, args);
        final Command foundedCommand = parseResult.getCommand();
        final int deep = parseResult.getDeep();
        args = ((args.length > deep) ? Arrays.copyOfRange(args, deep, args.length) : new String[0]);
        final ArgumentSearchResult argumentSearchResult = foundedCommand.searchForArgumentSet(sender, args);
        if (argumentSearchResult.isFounded() && argumentSearchResult.getErrorMessage() == null) {
            foundedCommand.onExecute(sender, args, argumentSearchResult.getFounded());
        }
        else {
            foundedCommand.onError(sender, label, args, argumentSearchResult);
        }
        return true;
    }
    
    public static Result parse(Command parentCommand, final Sender sender, String... args) {
        int deep = 0;
        while (args.length > 0) {
            final Command foundedCommand = parentCommand.getSubcommandFor(args[0], sender);
            if (foundedCommand == null) {
                break;
            }
            ++deep;
            parentCommand = foundedCommand;
            args = ((args.length > 1) ? Arrays.copyOfRange(args, 1, args.length) : new String[0]);
        }
        return new Result(parentCommand, deep);
    }
    
    public static class Result
    {
        Command command;
        int deep;
        
        public Result(final Command command, final int deep) {
            this.command = command;
            this.deep = deep;
        }
        
        public Command getCommand() {
            return this.command;
        }
        
        public int getDeep() {
            return this.deep;
        }
    }
}
