// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.lang.invoke.SerializedLambda;
import java.io.Serializable;
import java.util.Comparator;

@FunctionalInterface
public interface ShortComparator extends Comparator<Short>
{
    int compare(final short p0, final short p1);
    
    default ShortComparator reversed() {
        return ShortComparators.oppositeComparator(this);
    }
    
    @Deprecated
    default int compare(final Short ok1, final Short ok2) {
        return this.compare((short)ok1, (short)ok2);
    }
    
    default ShortComparator thenComparing(final ShortComparator second) {
        return (k1, k2) -> {
            final int comp = this.compare(k1, k2);
            return (comp == 0) ? second.compare(k1, k2) : comp;
        };
    }
    
    default Comparator<Short> thenComparing(final Comparator<? super Short> second) {
        if (second instanceof ShortComparator) {
            return this.thenComparing((ShortComparator)second);
        }
        return super.thenComparing(second);
    }
}
