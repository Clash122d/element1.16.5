// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.command.StringReader;
import java.util.function.Supplier;
import java.util.List;

public class ArgumentStrings<T> extends Argument<T>
{
    public ArgumentStrings(final String name) {
        super(name);
    }
    
    public ArgumentStrings(final String name, final List<String> exx) {
        super(name, () -> exx);
    }
    
    public ArgumentStrings(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        final String str = reader.readAll();
        if (str.isBlank()) {
            return;
        }
        argumentMap.put(this.name, this.process(sender, str));
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        this.addSuggestions(builder, this.tabCompleter(sender, reader.readAll()));
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        return str;
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
