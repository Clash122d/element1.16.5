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

public class ArgumentDouble<T> extends Argument<T>
{
    private double min;
    private double max;
    
    public ArgumentDouble(final String name) {
        super(name);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
    }
    
    public ArgumentDouble(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
    }
    
    public ArgumentDouble(final String name, final List<String> exx) {
        super(name, () -> exx);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
    }
    
    public ArgumentDouble(final String name, final double min) {
        super(name);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentDouble(final String name, final Supplier<List<String>> exx, final double min) {
        super(name, exx);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentDouble(final String name, final List<String> exx, final double min) {
        super(name, () -> exx);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentDouble(final String name, final double min, final double max) {
        super(name);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    public ArgumentDouble(final String name, final Supplier<List<String>> exx, final double min, final double max) {
        super(name, exx);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    public ArgumentDouble(final String name, final List<String> exx, final double min, final double max) {
        super(name, () -> exx);
        this.min = Double.MIN_VALUE;
        this.max = Double.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        if (!reader.hasNext()) {
            return;
        }
        final String str = ArgumentUtils.readString(reader);
        try {
            final double val = Double.parseDouble(str);
            if (val < this.min) {
                throw new CommandSyntaxError(Lang.getMessage("number-too-big"), new Object[] { val, this.min });
            }
            if (val > this.max) {
                throw new CommandSyntaxError(Lang.getMessage("number-too-small"), new Object[] { val, this.max });
            }
            argumentMap.put(this.name, val);
        }
        catch (final NumberFormatException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { str });
        }
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        if (!reader.hasNext()) {
            this.applyExx(builder);
            return;
        }
        this.process(sender, reader, argumentMap);
        this.applyExx(builder);
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
