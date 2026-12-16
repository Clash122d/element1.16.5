// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier.exceptions;

import net.skinsrestorer.shadow.brigadier.Message;
import net.skinsrestorer.shadow.brigadier.ImmutableStringReader;

public class Dynamic2CommandExceptionType implements CommandExceptionType
{
    private final Function function;
    
    public Dynamic2CommandExceptionType(final Function function) {
        this.function = function;
    }
    
    public CommandSyntaxException create(final Object a, final Object b) {
        return new CommandSyntaxException(this, this.function.apply(a, b));
    }
    
    public CommandSyntaxException createWithContext(final ImmutableStringReader reader, final Object a, final Object b) {
        return new CommandSyntaxException(this, this.function.apply(a, b), reader.getString(), reader.getCursor());
    }
    
    public interface Function
    {
        Message apply(final Object p0, final Object p1);
    }
}
