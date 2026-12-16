// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import java.util.List;
import java.util.function.Supplier;

public class ArgumentSetList<T> extends Argument<T>
{
    public final Supplier<List<String>> items;
    
    public ArgumentSetList(final String name, final List<String> items) {
        super(name, () -> items);
        this.items = (Supplier<List<String>>)(() -> items);
    }
    
    public ArgumentSetList(final String name, final Supplier<List<String>> exx, final List<String> items) {
        super(name, exx);
        this.items = (Supplier<List<String>>)(() -> items);
    }
    
    public ArgumentSetList(final String name, final List<String> exx, final List<String> items) {
        super(name, () -> exx);
        this.items = (Supplier<List<String>>)(() -> items);
    }
    
    public ArgumentSetList(final String name, final Supplier<List<String>> items) {
        super(name, items);
        this.items = items;
    }
    
    public ArgumentSetList(final String name, final Supplier<List<String>> exx, final Supplier<List<String>> items) {
        super(name, exx);
        this.items = items;
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return null;
        }
        final List<String> list = this.items.get();
        if (list.contains(str)) {
            return str;
        }
        if (list.size() > 10) {
            throw new CommandSyntaxError(Lang.getMessage("constant-not-found-more"), new Object[] { str, list.subList(0, 5), list.size() - 10 });
        }
        throw new CommandSyntaxError(Lang.getMessage("constant-not-found"), new Object[] { str, this.items.get() });
    }
    
    @Override
    public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return this.items.get();
        }
        return this.items.get().stream().filter(s -> s.startsWith(str)).toList();
    }
    
    @Override
    public boolean allowAsync() {
        return false;
    }
}
