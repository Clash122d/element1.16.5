// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.lang.invoke.SerializedLambda;
import java.io.Serializable;
import java.util.Comparator;

@FunctionalInterface
public interface DoubleComparator extends Comparator<Double>
{
    int compare(final double p0, final double p1);
    
    default DoubleComparator reversed() {
        return DoubleComparators.oppositeComparator(this);
    }
    
    @Deprecated
    default int compare(final Double ok1, final Double ok2) {
        return this.compare((double)ok1, (double)ok2);
    }
    
    default DoubleComparator thenComparing(final DoubleComparator second) {
        return (k1, k2) -> {
            final int comp = this.compare(k1, k2);
            return (comp == 0) ? second.compare(k1, k2) : comp;
        };
    }
    
    default Comparator<Double> thenComparing(final Comparator<? super Double> second) {
        if (second instanceof DoubleComparator) {
            return this.thenComparing((DoubleComparator)second);
        }
        return super.thenComparing(second);
    }
}
