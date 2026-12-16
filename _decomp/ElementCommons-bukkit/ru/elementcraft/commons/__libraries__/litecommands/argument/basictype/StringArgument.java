// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

import java.util.function.Function;

public class StringArgument extends AbstractBasicTypeArgument<String>
{
    public StringArgument() {
        super((Function<String, Object>)Function.identity(), () -> TypeUtils.STRING_SUGGESTION);
    }
}
