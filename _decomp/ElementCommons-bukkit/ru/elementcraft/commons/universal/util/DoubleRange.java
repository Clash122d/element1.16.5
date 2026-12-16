// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.util;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0002\b\b
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0006
                                                   \u0002\u0010\b
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010
                                                   \u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010\b¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/commons/universal/util/DoubleRange;", "", "min", "", "max", "<init>", "(DD)V", "getMin", "()D", "getMax", "random", "inside", "", "i", "toString", "", "component1", "component2", "copy", "equals", "other", "hashCode", "", "universal" })
public final class DoubleRange
{
    private final double min;
    private final double max;
    
    public DoubleRange(final double min, final double max) {
        this.min = min;
        this.max = max;
    }
    
    public final double getMin() {
        return this.min;
    }
    
    public final double getMax() {
        return this.max;
    }
    
    public final double random() {
        return ThreadLocalRandom.current().nextDouble(this.min, this.max + 1.0E-5);
    }
    
    public final boolean inside(final double i) {
        final double min = this.min;
        return i <= this.max && min <= i;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "DoubleRange{min=" + this.min + ", max=" + this.max;
    }
    
    public final double component1() {
        return this.min;
    }
    
    public final double component2() {
        return this.max;
    }
    
    @NotNull
    public final DoubleRange copy(final double min, final double max) {
        return new DoubleRange(min, max);
    }
    
    @Override
    public int hashCode() {
        int result = Double.hashCode(this.min);
        result = result * 31 + Double.hashCode(this.max);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoubleRange)) {
            return false;
        }
        final DoubleRange doubleRange = (DoubleRange)other;
        return Double.compare(this.min, doubleRange.min) == 0 && Double.compare(this.max, doubleRange.max) == 0;
    }
}
