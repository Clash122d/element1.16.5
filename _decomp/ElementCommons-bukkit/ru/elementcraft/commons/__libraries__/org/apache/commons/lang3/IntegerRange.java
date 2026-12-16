// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.util.Comparator;

public final class IntegerRange extends NumberRange<Integer>
{
    private static final long serialVersionUID = 1L;
    
    public static IntegerRange of(final int fromInclusive, final int toInclusive) {
        return of(Integer.valueOf(fromInclusive), Integer.valueOf(toInclusive));
    }
    
    public static IntegerRange of(final Integer fromInclusive, final Integer toInclusive) {
        return new IntegerRange(fromInclusive, toInclusive);
    }
    
    private IntegerRange(final Integer number1, final Integer number2) {
        super(number1, number2, null);
    }
}
