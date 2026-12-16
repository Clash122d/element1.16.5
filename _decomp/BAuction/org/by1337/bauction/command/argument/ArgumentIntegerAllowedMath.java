// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.argument;

import java.text.ParseException;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import org.by1337.bauction.util.common.NumberUtil;
import org.by1337.blib.math.MathParser;
import java.util.List;
import java.util.function.Supplier;
import org.by1337.blib.command.argument.ArgumentInteger;

public class ArgumentIntegerAllowedMath<T> extends ArgumentInteger<T>
{
    public ArgumentIntegerAllowedMath(final String name) {
        super(name);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final Supplier<List<String>> exx) {
        super(name, (Supplier)exx);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final List<String> exx) {
        super(name, (List)exx);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final int min) {
        super(name, min);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final Supplier<List<String>> exx, final int min) {
        super(name, (Supplier)exx, min);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final List<String> exx, final int min) {
        super(name, (List)exx, min);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final int min, final int max) {
        super(name, min, max);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final Supplier<List<String>> exx, final int min, final int max) {
        super(name, (Supplier)exx, min, max);
    }
    
    public ArgumentIntegerAllowedMath(final String name, final List<String> exx, final int min, final int max) {
        super(name, (List)exx, min, max);
    }
    
    public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return this.getExx();
        }
        try {
            String result = MathParser.math(String.format("math[%s]", str.replace(",", "").replace(".", "").replace("_", "").replace("k", "000").replace("K", "000").replace("\u043a", "000").replace("\u041a", "000")), false);
            super.process((Object)sender, result);
            final int money = NumberUtil.tryParse(result);
            if (money != 0) {
                result = NumberUtil.getMoneyFormattedString(money);
            }
            return List.of(result);
        }
        catch (final ParseException | NumberFormatException | ArithmeticException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { str });
        }
    }
    
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        try {
            return super.process((Object)sender, MathParser.math(String.format("math[%s]", str.replace(",", "").replace(".", "").replace("_", "").replace("k", "000").replace("K", "000").replace("\u043a", "000").replace("\u041a", "000")), false));
        }
        catch (final ParseException | NumberFormatException | ArithmeticException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { str });
        }
    }
}
