// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import net.skinsrestorer.shadow.brigadier.context.CommandContext;
import net.skinsrestorer.shadow.brigadier.Command;

public class CommandInjectHelp<T> implements Command<T>
{
    private final CommandHelpData helpData;
    private final Command<T> delegate;
    
    @Override
    public int run(final CommandContext<T> context) throws CommandSyntaxException {
        return this.delegate.run(context);
    }
    
    public CommandInjectHelp(final CommandHelpData helpData, final Command<T> delegate) {
        this.helpData = helpData;
        this.delegate = delegate;
    }
    
    public CommandHelpData getHelpData() {
        return this.helpData;
    }
}
