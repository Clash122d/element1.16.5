// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

import java.math.BigInteger;

public class BigIntegerArgument extends AbstractBasicTypeArgument<BigInteger>
{
    public BigIntegerArgument() {
        super(BigInteger::new, () -> TypeUtils.NUMBER_SUGGESTION);
    }
}
