// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

import org.by1337.blib.text.MessageFormatter;

public class CommandSyntaxError extends CommandException
{
    public CommandSyntaxError(final String message) {
        super(message);
    }
    
    public CommandSyntaxError(final String message, final Object... objects) {
        super(MessageFormatter.apply(message, objects));
    }
    
    public CommandSyntaxError() {
    }
    
    public static <T> T ifNull(final T obj) throws CommandSyntaxError {
        if (obj == null) {
            throw new CommandSyntaxError();
        }
        return obj;
    }
    
    public static <T> T ifNull(final T obj, final String message) throws CommandSyntaxError {
        if (obj == null) {
            throw new CommandSyntaxError(message);
        }
        return obj;
    }
    
    public static <T> T ifNull(final T obj, final String message, final Object... objects) throws CommandSyntaxError {
        if (obj == null) {
            throw new CommandSyntaxError(message, objects);
        }
        return obj;
    }
    
    public static <T> void ifNotNull(final T obj) throws CommandSyntaxError {
        if (obj != null) {
            throw new CommandSyntaxError();
        }
    }
    
    public static <T> void ifNotNull(final T obj, final String message) throws CommandSyntaxError {
        if (obj != null) {
            throw new CommandSyntaxError(message);
        }
    }
    
    public static <T> void ifNotNull(final T obj, final String message, final Object... objects) throws CommandSyntaxError {
        if (obj != null) {
            throw new CommandSyntaxError(message, objects);
        }
    }
}
