// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.lang.Lang;
import org.by1337.blib.command.CommandSyntaxError;
import java.util.List;
import java.util.function.Supplier;

public class ArgumentInteger<T> extends Argument<T>
{
    private int min;
    private int max;
    
    public ArgumentInteger(final String name) {
        super(name);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
    }
    
    public ArgumentInteger(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
    }
    
    public ArgumentInteger(final String name, final List<String> exx) {
        super(name, () -> exx);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
    }
    
    public ArgumentInteger(final String name, final int min) {
        super(name);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentInteger(final String name, final Supplier<List<String>> exx, final int min) {
        super(name, exx);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentInteger(final String name, final List<String> exx, final int min) {
        super(name, () -> exx);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentInteger(final String name, final int min, final int max) {
        super(name);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    public ArgumentInteger(final String name, final Supplier<List<String>> exx, final int min, final int max) {
        super(name, exx);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    public ArgumentInteger(final String name, final List<String> exx, final int min, final int max) {
        super(name, () -> exx);
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    @Override
    public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return this.getExx();
        }
        this.process(sender, str);
        return this.getExx();
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return 0;
        }
        try {
            final int val = Integer.parseInt(str);
            if (val < this.min) {
                throw new CommandSyntaxError(Lang.getMessage("number-too-big"), new Object[] { val, this.min });
            }
            if (val > this.max) {
                throw new CommandSyntaxError(Lang.getMessage("number-too-small"), new Object[] { val, this.max });
            }
            return val;
        }
        catch (final NumberFormatException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { str });
        }
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
