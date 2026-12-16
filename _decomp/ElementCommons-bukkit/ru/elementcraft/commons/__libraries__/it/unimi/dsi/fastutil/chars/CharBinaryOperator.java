// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.IntBinaryOperator;
import java.util.function.BinaryOperator;

@FunctionalInterface
public interface CharBinaryOperator extends BinaryOperator<Character>, IntBinaryOperator
{
    char apply(final char p0, final char p1);
    
    @Deprecated
    default int applyAsInt(final int x, final int y) {
        return this.apply(SafeMath.safeIntToChar(x), SafeMath.safeIntToChar(y));
    }
    
    @Deprecated
    default Character apply(final Character x, final Character y) {
        return this.apply((char)x, (char)y);
    }
}
