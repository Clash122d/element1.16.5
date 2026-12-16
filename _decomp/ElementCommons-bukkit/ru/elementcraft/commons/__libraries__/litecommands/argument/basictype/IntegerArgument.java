// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

public class IntegerArgument extends AbstractBasicTypeArgument<Integer>
{
    public IntegerArgument() {
        super(Integer::parseInt, () -> TypeUtils.NUMBER_SUGGESTION);
    }
}
