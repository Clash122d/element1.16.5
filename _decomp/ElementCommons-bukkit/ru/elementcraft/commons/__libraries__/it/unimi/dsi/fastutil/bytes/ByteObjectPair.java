// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ByteObjectPair<V> extends Pair<Byte, V>
{
    byte leftByte();
    
    @Deprecated
    default Byte left() {
        return this.leftByte();
    }
    
    default ByteObjectPair<V> left(final byte l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ByteObjectPair<V> left(final Byte l) {
        return this.left((byte)l);
    }
    
    default byte firstByte() {
        return this.leftByte();
    }
    
    @Deprecated
    default Byte first() {
        return this.firstByte();
    }
    
    default ByteObjectPair<V> first(final byte l) {
        return this.left(l);
    }
    
    @Deprecated
    default ByteObjectPair<V> first(final Byte l) {
        return this.first((byte)l);
    }
    
    default byte keyByte() {
        return this.firstByte();
    }
    
    @Deprecated
    default Byte key() {
        return this.keyByte();
    }
    
    default ByteObjectPair<V> key(final byte l) {
        return this.left(l);
    }
    
    @Deprecated
    default ByteObjectPair<V> key(final Byte l) {
        return this.key((byte)l);
    }
    
    default <V> ByteObjectPair<V> of(final byte left, final V right) {
        return new ByteObjectImmutablePair<V>(left, right);
    }
    
    default <V> Comparator<ByteObjectPair<V>> lexComparator() {
        return (x, y) -> {
            final int t = Byte.compare(x.leftByte(), y.leftByte());
            if (t != 0) {
                return t;
            }
            else {
                return ((Comparable)x.right()).compareTo(y.right());
            }
        };
    }
}
