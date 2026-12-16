// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.lang.invoke.SerializedLambda;
import java.io.Serializable;
import java.util.Comparator;

@FunctionalInterface
public interface FloatComparator extends Comparator<Float>
{
    int compare(final float p0, final float p1);
    
    default FloatComparator reversed() {
        return FloatComparators.oppositeComparator(this);
    }
    
    @Deprecated
    default int compare(final Float ok1, final Float ok2) {
        return this.compare((float)ok1, (float)ok2);
    }
    
    default FloatComparator thenComparing(final FloatComparator second) {
        return (k1, k2) -> {
            final int comp = this.compare(k1, k2);
            return (comp == 0) ? second.compare(k1, k2) : comp;
        };
    }
    
    default Comparator<Float> thenComparing(final Comparator<? super Float> second) {
        if (second instanceof FloatComparator) {
            return this.thenComparing((FloatComparator)second);
        }
        return super.thenComparing(second);
    }
}
