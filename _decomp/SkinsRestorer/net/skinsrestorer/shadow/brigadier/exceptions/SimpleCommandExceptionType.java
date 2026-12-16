// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier.exceptions;

import net.skinsrestorer.shadow.brigadier.ImmutableStringReader;
import net.skinsrestorer.shadow.brigadier.Message;

public class SimpleCommandExceptionType implements CommandExceptionType
{
    private final Message message;
    
    public SimpleCommandExceptionType(final Message message) {
        this.message = message;
    }
    
    public CommandSyntaxException create() {
        return new CommandSyntaxException(this, this.message);
    }
    
    public CommandSyntaxException createWithContext(final ImmutableStringReader reader) {
        return new CommandSyntaxException(this, this.message, reader.getString(), reader.getCursor());
    }
    
    @Override
    public String toString() {
        return this.message.getString();
    }
}
