// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import java.text.ParseException;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import org.by1337.blib.math.MathParser;
import java.util.List;
import java.util.function.Supplier;

public class ArgumentIntegerAllowedMath<T> extends ArgumentInteger<T>
{
    public ArgumentIntegerAllowedMath(final String name) {
        super(name);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final Supplier<List<String>> exx) {
        super(name, exx);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final List<String> exx) {
        super(name, exx);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final int min) {
        super(name, min);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final Supplier<List<String>> exx, final int min) {
        super(name, exx, min);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final List<String> exx, final int min) {
        super(name, exx, min);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final int min, final int max) {
        super(name, min, max);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final Supplier<List<String>> exx, final int min, final int max) {
        super(name, exx, min, max);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final List<String> exx, final int min, final int max) {
        super(name, exx, min, max);
    }
    
    @Override
    public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return this.getExx();
        }
        try {
            final String str2 = MathParser.math(String.format("math[%s]", str.replace("_", "").replace("k", "000").replace("K", "000").replace("\u043a", "000").replace("\u041a", "000")), false);
            super.process(sender, str2);
            return List.of(str2);
        }
        catch (final ParseException | NumberFormatException | ArithmeticException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { str });
        }
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        try {
            return super.process(sender, MathParser.math(String.format("math[%s]", str.replace("_", "").replace("k", "000").replace("K", "000").replace("\u043a", "000").replace("\u041a", "000")), false));
        }
        catch (final ParseException | NumberFormatException | ArithmeticException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { str });
        }
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
