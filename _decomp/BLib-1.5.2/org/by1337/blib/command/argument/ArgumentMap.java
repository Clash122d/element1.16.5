// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import org.jetbrains.annotations.NotNull;
import java.util.HashMap;

public class ArgumentMap<KEY, VAL> extends HashMap<KEY, VAL>
{
    public VAL getOrThrow(@NotNull final KEY key) throws CommandSyntaxError {
        final VAL v = this.getOrDefault(key, null);
        CommandSyntaxError.ifNull(v);
        return v;
    }
    
    public VAL getOrThrow(@NotNull final KEY key, @NotNull final String message) throws CommandSyntaxError {
        final VAL v = this.getOrDefault(key, null);
        CommandSyntaxError.ifNull(v, message);
        return v;
    }
    
    public VAL getOrThrow(@NotNull final KEY key, @NotNull final String message, final Object... objects) throws CommandSyntaxError {
        final VAL v = this.getOrDefault(key, null);
        CommandSyntaxError.ifNull(v, message, objects);
        return v;
    }
    
    public void isNull(@NotNull final KEY key) throws CommandSyntaxError {
        CommandSyntaxError.ifNotNull(this.getOrDefault(key, null));
    }
    
    public void isNull(@NotNull final KEY key, @NotNull final String message) throws CommandSyntaxError {
        CommandSyntaxError.ifNotNull(this.getOrDefault(key, null), message);
    }
    
    public void isNull(@NotNull final KEY key, @NotNull final String message, final Object... objects) throws CommandSyntaxError {
        CommandSyntaxError.ifNotNull(this.getOrDefault(key, null), message, objects);
    }
}
