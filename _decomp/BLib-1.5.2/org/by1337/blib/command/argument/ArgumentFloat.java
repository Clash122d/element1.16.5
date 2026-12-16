// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import java.util.List;
import java.util.function.Supplier;

public class ArgumentFloat<T> extends Argument<T>
{
    private float min;
    private float max;
    
    public ArgumentFloat(final String name) {
        super(name);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
    }
    
    public ArgumentFloat(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
    }
    
    public ArgumentFloat(final String name, final List<String> exx) {
        super(name, () -> exx);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
    }
    
    public ArgumentFloat(final String name, final float min) {
        super(name);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentFloat(final String name, final Supplier<List<String>> exx, final float min) {
        super(name, exx);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentFloat(final String name, final List<String> exx, final float min) {
        super(name, () -> exx);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
        this.min = min;
    }
    
    public ArgumentFloat(final String name, final float min, final float max) {
        super(name);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    public ArgumentFloat(final String name, final Supplier<List<String>> exx, final float min, final float max) {
        super(name, exx);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    public ArgumentFloat(final String name, final List<String> exx, final float min, final float max) {
        super(name, () -> exx);
        this.min = Float.MIN_VALUE;
        this.max = Float.MAX_VALUE;
        this.min = min;
        this.max = max;
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return 0;
        }
        try {
            final float val = Float.parseFloat(str);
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
