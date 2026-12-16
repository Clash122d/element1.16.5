// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

public class ByteArgument extends AbstractBasicTypeArgument<Byte>
{
    public ByteArgument() {
        super(Byte::parseByte, () -> TypeUtils.NUMBER_SHORT_SUGGESTION);
    }
}
