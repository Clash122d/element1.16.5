// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.util.number.NumberFormatter;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.text.ParseException;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import org.by1337.blib.math.DoubleMathParser;
import org.by1337.blib.command.StringReader;
import java.util.List;
import java.util.function.Supplier;

public class ArgumentFormattedDouble<T> extends Argument<T>
{
    public ArgumentFormattedDouble(final String name) {
        super(name);
    }
    
    public ArgumentFormattedDouble(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
    }
    
    public ArgumentFormattedDouble(final String name, final List<String> exx) {
        super(name, () -> exx);
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        if (!reader.hasNext()) {
            return;
        }
        final String input = ArgumentUtils.readString(reader);
        try {
            final String s = DoubleMathParser.math(this.replaceK(input).replace("_", "").replace(",", ""));
            argumentMap.put(this.name, Double.parseDouble(s));
        }
        catch (final ParseException | NumberFormatException | ArithmeticException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { input });
        }
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        if (!reader.hasNext()) {
            this.addSuggestions(builder, this.getExx());
            return;
        }
        final String input = ArgumentUtils.readString(reader);
        try {
            final String s = DoubleMathParser.math(this.replaceK(input).replace("_", "").replace(",", ""));
            final Double d = Double.parseDouble(s);
            builder.suggest(NumberFormatter.formatNumberK(d));
            builder.suggest(NumberFormatter.formatNumberWithThousandsSeparator(d, ".", ","));
        }
        catch (final ParseException | NumberFormatException | ArithmeticException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { input });
        }
    }
    
    private String replaceK(final String input) {
        final String[] parts = input.split("\\.");
        if (parts.length == 2) {
            return parts[0] + "." + parts[1].replace("K", "*1000").replace("k", "*1000").replace("\u043a", "*1000").replace("\u041a", "*1000");
        }
        return input.replace("K", "*1000").replace("k", "*1000").replace("\u043a", "*1000").replace("\u041a", "*1000");
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
