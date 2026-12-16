// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.lang.Lang;
import org.by1337.blib.command.CommandSyntaxError;
import java.util.List;
import java.util.function.Supplier;

public class ArgumentLong<T> extends Argument<T>
{
    private long min;
    private long max;
    
    public ArgumentLong(final String name) {
        super(name);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
    }
    
    public ArgumentLong(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
    }
    
    public ArgumentLong(final String name, final List<String> exx) {
        super(name, () -> exx);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
    }
    
    public ArgumentLong(final String name, final long min) {
        super(name);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentLong(final String name, final Supplier<List<String>> exx, final long min) {
        super(name, exx);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentLong(final String name, final List<String> exx, final long min) {
        super(name, () -> exx);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentLong(final String name, final long min, final long max) {
        super(name);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    public ArgumentLong(final String name, final Supplier<List<String>> exx, final long min, final long max) {
        super(name, exx);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    public ArgumentLong(final String name, final List<String> exx, final long min, final long max) {
        super(name, () -> exx);
        this.min = Long.MIN_VALUE;
        this.max = Long.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    @Override
    public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return super.getExx();
        }
        return super.tabCompleter(sender, str);
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return 0L;
        }
        try {
            final long val = Long.parseLong(str);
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
