// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ShortObjectPair<V> extends Pair<Short, V>
{
    short leftShort();
    
    @Deprecated
    default Short left() {
        return this.leftShort();
    }
    
    default ShortObjectPair<V> left(final short l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ShortObjectPair<V> left(final Short l) {
        return this.left((short)l);
    }
    
    default short firstShort() {
        return this.leftShort();
    }
    
    @Deprecated
    default Short first() {
        return this.firstShort();
    }
    
    default ShortObjectPair<V> first(final short l) {
        return this.left(l);
    }
    
    @Deprecated
    default ShortObjectPair<V> first(final Short l) {
        return this.first((short)l);
    }
    
    default short keyShort() {
        return this.firstShort();
    }
    
    @Deprecated
    default Short key() {
        return this.keyShort();
    }
    
    default ShortObjectPair<V> key(final short l) {
        return this.left(l);
    }
    
    @Deprecated
    default ShortObjectPair<V> key(final Short l) {
        return this.key((short)l);
    }
    
    default <V> ShortObjectPair<V> of(final short left, final V right) {
        return new ShortObjectImmutablePair<V>(left, right);
    }
    
    default <V> Comparator<ShortObjectPair<V>> lexComparator() {
        return (x, y) -> {
            final int t = Short.compare(x.leftShort(), y.leftShort());
            if (t != 0) {
                return t;
            }
            else {
                return ((Comparable)x.right()).compareTo(y.right());
            }
        };
    }
}
