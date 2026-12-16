// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

import java.math.BigDecimal;

public class BigDecimalArgument extends AbstractBasicTypeArgument<BigDecimal>
{
    public BigDecimalArgument() {
        super(BigDecimal::new, () -> TypeUtils.DECIMAL_SUGGESTION);
    }
}
