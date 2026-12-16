// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.util;

public final class Penalty
{
    public static final Penalty ZERO_PENALTY;
    public static final Penalty INFINITE_PENALTY;
    private final int value;
    
    public static Penalty toPenalty(final int value) {
        switch (value) {
            case 0: {
                return Penalty.ZERO_PENALTY;
            }
            case Integer.MAX_VALUE: {
                return Penalty.INFINITE_PENALTY;
            }
            default: {
                return new Penalty(value);
            }
        }
    }
    
    private Penalty(final int value) {
        this.value = value;
    }
    
    public Penalty add(final Penalty value) {
        return this.add(value.getValue());
    }
    
    public Penalty add(final int value) {
        final long p = this.getValue() + (long)value;
        return toPenalty(truncate(p));
    }
    
    public int getValue() {
        return this.value;
    }
    
    public boolean isInfinitePenalty() {
        return this.value == Integer.MAX_VALUE;
    }
    
    @Override
    public String toString() {
        return "Penalty: " + (this.isInfinitePenalty() ? "INF" : Integer.toString(this.getValue()));
    }
    
    public static int truncate(long penalty) {
        penalty = Math.min(2147483647L, penalty);
        penalty = Math.max(-2147483648L, penalty);
        return (int)penalty;
    }
    
    static {
        ZERO_PENALTY = new Penalty(0);
        INFINITE_PENALTY = new Penalty(Integer.MAX_VALUE);
    }
}
