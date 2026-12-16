// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.lang.invoke.SerializedLambda;
import java.io.Serializable;
import java.util.Comparator;

@FunctionalInterface
public interface LongComparator extends Comparator<Long>
{
    int compare(final long p0, final long p1);
    
    default LongComparator reversed() {
        return LongComparators.oppositeComparator(this);
    }
    
    @Deprecated
    default int compare(final Long ok1, final Long ok2) {
        return this.compare((long)ok1, (long)ok2);
    }
    
    default LongComparator thenComparing(final LongComparator second) {
        return (k1, k2) -> {
            final int comp = this.compare(k1, k2);
            return (comp == 0) ? second.compare(k1, k2) : comp;
        };
    }
    
    default Comparator<Long> thenComparing(final Comparator<? super Long> second) {
        if (second instanceof LongComparator) {
            return this.thenComparing((LongComparator)second);
        }
        return super.thenComparing(second);
    }
}
