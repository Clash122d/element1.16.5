// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import org.by1337.blib.command.StringReader;
import java.util.List;
import java.util.function.Supplier;

public class ArgumentChoice<T> extends Argument<T>
{
    public final Supplier<List<String>> items;
    
    public ArgumentChoice(final String name, final List<String> items) {
        super(name, () -> items);
        this.items = (Supplier<List<String>>)(() -> items);
    }
    
    public ArgumentChoice(final String name, final Supplier<List<String>> exx, final List<String> items) {
        super(name, exx);
        this.items = (Supplier<List<String>>)(() -> items);
    }
    
    public ArgumentChoice(final String name, final List<String> exx, final List<String> items) {
        super(name, () -> exx);
        this.items = (Supplier<List<String>>)(() -> items);
    }
    
    public ArgumentChoice(final String name, final Supplier<List<String>> items) {
        super(name, items);
        this.items = items;
    }
    
    public ArgumentChoice(final String name, final Supplier<List<String>> exx, final Supplier<List<String>> items) {
        super(name, exx);
        this.items = items;
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        final String str = reader.hasNext() ? ArgumentUtils.readString(reader) : "";
        if (str.isEmpty()) {
            return;
        }
        final List<String> list = this.items.get();
        if (list.contains(str)) {
            argumentMap.put(this.name, str);
            return;
        }
        if (list.size() > 10) {
            throw new CommandSyntaxError(Lang.getMessage("constant-not-found-more"), new Object[] { str, list.subList(0, 5), list.size() - 10 });
        }
        throw new CommandSyntaxError(Lang.getMessage("constant-not-found"), new Object[] { str, this.items.get() });
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        final String str = reader.hasNext() ? ArgumentUtils.readString(reader) : "";
        if (str.isEmpty()) {
            this.addSuggestions(builder, ArgumentUtils.quoteAndEscapeIfNeeded(this.items.get()));
        }
        else {
            this.addSuggestions(builder, ArgumentUtils.quoteAndEscapeIfNeeded(this.items.get().stream().filter(s -> s.startsWith(str)).toList()));
        }
    }
}
