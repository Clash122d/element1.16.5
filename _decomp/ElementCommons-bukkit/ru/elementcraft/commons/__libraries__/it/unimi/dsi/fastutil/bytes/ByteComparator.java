// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.lang.invoke.SerializedLambda;
import java.io.Serializable;
import java.util.Comparator;

@FunctionalInterface
public interface ByteComparator extends Comparator<Byte>
{
    int compare(final byte p0, final byte p1);
    
    default ByteComparator reversed() {
        return ByteComparators.oppositeComparator(this);
    }
    
    @Deprecated
    default int compare(final Byte ok1, final Byte ok2) {
        return this.compare((byte)ok1, (byte)ok2);
    }
    
    default ByteComparator thenComparing(final ByteComparator second) {
        return (k1, k2) -> {
            final int comp = this.compare(k1, k2);
            return (comp == 0) ? second.compare(k1, k2) : comp;
        };
    }
    
    default Comparator<Byte> thenComparing(final Comparator<? super Byte> second) {
        if (second instanceof ByteComparator) {
            return this.thenComparing((ByteComparator)second);
        }
        return super.thenComparing(second);
    }
}
