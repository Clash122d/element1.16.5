// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.function.BinaryOperator;

@FunctionalInterface
public interface BooleanBinaryOperator extends BinaryOperator<Boolean>
{
    boolean apply(final boolean p0, final boolean p1);
    
    @Deprecated
    default Boolean apply(final Boolean x, final Boolean y) {
        return this.apply((boolean)x, (boolean)y);
    }
}
