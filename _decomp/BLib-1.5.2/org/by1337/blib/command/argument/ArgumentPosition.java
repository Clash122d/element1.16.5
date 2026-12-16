// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import java.util.function.Supplier;
import java.util.List;
import org.bukkit.command.CommandSender;

public class ArgumentPosition<T extends CommandSender> extends Argument<T>
{
    protected final ArgumentPositionType type;
    
    public ArgumentPosition(final String name, final ArgumentPositionType type) {
        super(name);
        this.type = type;
    }
    
    public ArgumentPosition(final String name, final List<String> exx, final ArgumentPositionType type) {
        super(name, () -> exx);
        this.type = type;
    }
    
    public ArgumentPosition(final String name, final Supplier<List<String>> exx, final ArgumentPositionType type) {
        super(name, exx);
        this.type = type;
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return null;
        }
        try {
            if (str.equals("~")) {
                return switch (this.type.ordinal()) {
                    default -> throw new IncompatibleClassChangeError();
                    case 0 -> PositionUtil.getXIfPlayer(sender).doubleValue();
                    case 1 -> PositionUtil.getYIfPlayer(sender).doubleValue();
                    case 2 -> PositionUtil.getZIfPlayer(sender).doubleValue();
                };
            }
            return Double.parseDouble(str);
        }
        catch (final NumberFormatException e) {
            throw new CommandSyntaxError(Lang.getMessage("nan"), new Object[] { str });
        }
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
    
    public enum ArgumentPositionType
    {
        X, 
        Y, 
        Z;
    }
}
