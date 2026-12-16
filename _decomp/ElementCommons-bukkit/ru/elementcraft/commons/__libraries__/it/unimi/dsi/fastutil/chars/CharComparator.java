// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.lang.invoke.SerializedLambda;
import java.io.Serializable;
import java.util.Comparator;

@FunctionalInterface
public interface CharComparator extends Comparator<Character>
{
    int compare(final char p0, final char p1);
    
    default CharComparator reversed() {
        return CharComparators.oppositeComparator(this);
    }
    
    @Deprecated
    default int compare(final Character ok1, final Character ok2) {
        return this.compare((char)ok1, (char)ok2);
    }
    
    default CharComparator thenComparing(final CharComparator second) {
        return (k1, k2) -> {
            final int comp = this.compare(k1, k2);
            return (comp == 0) ? second.compare(k1, k2) : comp;
        };
    }
    
    default Comparator<Character> thenComparing(final Comparator<? super Character> second) {
        if (second instanceof CharComparator) {
            return this.thenComparing((CharComparator)second);
        }
        return super.thenComparing(second);
    }
}
