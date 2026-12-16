// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import org.by1337.blib.chat.util.InvalidCharacters;
import java.util.function.Supplier;
import java.util.List;

public class ArgumentValidCharacters<T> extends Argument<T>
{
    public ArgumentValidCharacters(final String name) {
        super(name);
    }
    
    public ArgumentValidCharacters(final String name, final List<String> exx) {
        super(name, () -> exx);
    }
    
    public ArgumentValidCharacters(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        final String invalidChars = InvalidCharacters.getInvalidCharacters(str);
        if (!invalidChars.isEmpty()) {
            throw new CommandSyntaxError(Lang.getMessage("invalid-characters"), new Object[] { invalidChars });
        }
        return str;
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
