// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ObjectDoublePair<K> extends Pair<K, Double>
{
    double rightDouble();
    
    @Deprecated
    default Double right() {
        return this.rightDouble();
    }
    
    default ObjectDoublePair<K> right(final double r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ObjectDoublePair<K> right(final Double l) {
        return this.right((double)l);
    }
    
    default double secondDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double second() {
        return this.secondDouble();
    }
    
    default ObjectDoublePair<K> second(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default ObjectDoublePair<K> second(final Double l) {
        return this.second((double)l);
    }
    
    default double valueDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double value() {
        return this.valueDouble();
    }
    
    default ObjectDoublePair<K> value(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default ObjectDoublePair<K> value(final Double l) {
        return this.value((double)l);
    }
    
    default <K> ObjectDoublePair<K> of(final K left, final double right) {
        return new ObjectDoubleImmutablePair<K>(left, right);
    }
    
    default <K> Comparator<ObjectDoublePair<K>> lexComparator() {
        return (x, y) -> {
            final int t = ((Comparable)x.left()).compareTo(y.left());
            if (t != 0) {
                return t;
            }
            else {
                return Double.compare(x.rightDouble(), y.rightDouble());
            }
        };
    }
}
