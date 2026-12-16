// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ObjectShortPair<K> extends Pair<K, Short>
{
    short rightShort();
    
    @Deprecated
    default Short right() {
        return this.rightShort();
    }
    
    default ObjectShortPair<K> right(final short r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ObjectShortPair<K> right(final Short l) {
        return this.right((short)l);
    }
    
    default short secondShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short second() {
        return this.secondShort();
    }
    
    default ObjectShortPair<K> second(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default ObjectShortPair<K> second(final Short l) {
        return this.second((short)l);
    }
    
    default short valueShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short value() {
        return this.valueShort();
    }
    
    default ObjectShortPair<K> value(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default ObjectShortPair<K> value(final Short l) {
        return this.value((short)l);
    }
    
    default <K> ObjectShortPair<K> of(final K left, final short right) {
        return new ObjectShortImmutablePair<K>(left, right);
    }
    
    default <K> Comparator<ObjectShortPair<K>> lexComparator() {
        return (x, y) -> {
            final int t = ((Comparable)x.left()).compareTo(y.left());
            if (t != 0) {
                return t;
            }
            else {
                return Short.compare(x.rightShort(), y.rightShort());
            }
        };
    }
}
