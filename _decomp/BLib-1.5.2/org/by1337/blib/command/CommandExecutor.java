// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

import org.by1337.blib.command.argument.ArgumentMap;

@FunctionalInterface
public interface CommandExecutor<T>
{
    @Deprecated(since = "1.0.7")
    void executes(final T p0, final ArgumentMap<String, Object> p1) throws CommandException;
    
    default void execute(final T sender, final ArgumentMap<String, Object> args) throws CommandException {
        this.executes(sender, args);
    }
}
