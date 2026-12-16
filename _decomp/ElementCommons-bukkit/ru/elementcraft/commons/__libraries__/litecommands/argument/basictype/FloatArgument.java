// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

public class FloatArgument extends AbstractBasicTypeArgument<Float>
{
    public FloatArgument() {
        super(Float::parseFloat, () -> TypeUtils.DECIMAL_SUGGESTION);
    }
}
