// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.util.Comparator;

public final class DoubleRange extends NumberRange<Double>
{
    private static final long serialVersionUID = 1L;
    
    public static DoubleRange of(final double fromInclusive, final double toInclusive) {
        return of(Double.valueOf(fromInclusive), Double.valueOf(toInclusive));
    }
    
    public static DoubleRange of(final Double fromInclusive, final Double toInclusive) {
        return new DoubleRange(fromInclusive, toInclusive);
    }
    
    private DoubleRange(final Double number1, final Double number2) {
        super(number1, number2, null);
    }
}
