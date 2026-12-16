// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

public class LongArgument extends AbstractBasicTypeArgument<Long>
{
    public LongArgument() {
        super(Long::parseLong, () -> TypeUtils.NUMBER_SUGGESTION);
    }
}
