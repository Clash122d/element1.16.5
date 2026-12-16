// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

public class DoubleArgument extends AbstractBasicTypeArgument<Double>
{
    public DoubleArgument() {
        super(Double::parseDouble, () -> TypeUtils.DECIMAL_SUGGESTION);
    }
}
