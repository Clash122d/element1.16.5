// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

public class ShortArgument extends AbstractBasicTypeArgument<Short>
{
    public ShortArgument() {
        super(Short::parseShort, () -> TypeUtils.NUMBER_SHORT_SUGGESTION);
    }
}
