// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

import ru.elementcraft.commons.__libraries__.panda_std.Option;

public class BooleanArgument extends AbstractBasicTypeArgument<Boolean>
{
    public BooleanArgument() {
        super(BooleanArgument::parse, () -> TypeUtils.BOOLEAN_SUGGESTION);
    }
    
    private static Boolean parse(final String argument) {
        return Option.of(argument).filter(arg -> arg.equalsIgnoreCase("true") || arg.equalsIgnoreCase("false")).map(Boolean::parseBoolean).orThrow(() -> new NumberFormatException("Argument is not boolean"));
    }
}
