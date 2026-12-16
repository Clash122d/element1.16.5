// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import java.util.Iterator;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import org.by1337.blib.command.StringReader;
import java.util.function.Supplier;
import java.util.List;

public class ArgumentBoolean<T> extends Argument<T>
{
    private static final List<String> TRUE_FALSE;
    private static final Supplier<List<String>> TRUE_FALSE_SUPPLIER;
    
    public ArgumentBoolean(final String name) {
        super(name, ArgumentBoolean.TRUE_FALSE_SUPPLIER);
    }
    
    @Deprecated
    public ArgumentBoolean(final String name, final List<String> items) {
        super(name, ArgumentBoolean.TRUE_FALSE_SUPPLIER);
    }
    
    @Deprecated
    public ArgumentBoolean(final String name, final Supplier<List<String>> exx, final List<String> items) {
        super(name, ArgumentBoolean.TRUE_FALSE_SUPPLIER);
    }
    
    @Deprecated
    public ArgumentBoolean(final String name, final Supplier<List<String>> exx) {
        super(name, ArgumentBoolean.TRUE_FALSE_SUPPLIER);
    }
    
    @Deprecated
    public ArgumentBoolean(final String name, final Supplier<List<String>> exx, final Supplier<List<String>> items) {
        super(name, ArgumentBoolean.TRUE_FALSE_SUPPLIER);
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        if (!reader.hasNext()) {
            return;
        }
        final String string;
        final String str = string = ArgumentUtils.readString(reader);
        switch (string) {
            case "true": {
                argumentMap.put(this.name, true);
                break;
            }
            case "false": {
                argumentMap.put(this.name, false);
                break;
            }
            default: {
                throw new CommandSyntaxError(Lang.getMessage("expected-2"), new Object[] { true, false });
            }
        }
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        if (!reader.hasNext()) {
            builder.suggest("true");
            builder.suggest("false");
            return;
        }
        final String string2;
        final String str = string2 = ArgumentUtils.readString(reader);
        switch (string2) {
            case "true": {
                argumentMap.put(this.name, true);
                break;
            }
            case "false": {
                argumentMap.put(this.name, false);
                break;
            }
            default: {
                for (final String string : ArgumentBoolean.TRUE_FALSE) {
                    if (string.startsWith(str)) {
                        builder.suggest(string);
                        return;
                    }
                }
                throw new CommandSyntaxError(Lang.getMessage("expected-2"), new Object[] { true, false });
            }
        }
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
    
    static {
        TRUE_FALSE = List.of("true", "false");
        TRUE_FALSE_SUPPLIER = (() -> ArgumentBoolean.TRUE_FALSE);
    }
}
