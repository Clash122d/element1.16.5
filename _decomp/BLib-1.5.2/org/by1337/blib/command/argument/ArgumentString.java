// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import java.util.Collection;
import java.util.ArrayList;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.by1337.blib.command.StringReader;
import java.util.function.Supplier;
import java.util.List;

public class ArgumentString<T> extends Argument<T>
{
    public ArgumentString(final String name) {
        super(name);
    }
    
    public ArgumentString(final String name, final List<String> exx) {
        super(name, () -> exx);
    }
    
    public ArgumentString(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        if (!reader.hasNext()) {
            this.addSuggestions(builder, ArgumentUtils.quoteAndEscapeIfNeeded(this.getExx()));
            return;
        }
        final String str = ArgumentUtils.readString(reader);
        final ArrayList<String> list = new ArrayList<String>(this.getExx());
        list.removeIf(s -> !s.startsWith(str));
        list.add(str);
        argumentMap.put(this.name, str);
        this.addSuggestions(builder, ArgumentUtils.quoteAndEscapeIfNeeded(list));
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        if (!reader.hasNext()) {
            return;
        }
        final String str = ArgumentUtils.readString(reader);
        if (str.isBlank()) {
            return;
        }
        argumentMap.put(this.name, str);
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
