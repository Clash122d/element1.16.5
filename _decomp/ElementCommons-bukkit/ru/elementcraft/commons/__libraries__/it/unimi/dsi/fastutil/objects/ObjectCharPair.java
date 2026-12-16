// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ObjectCharPair<K> extends Pair<K, Character>
{
    char rightChar();
    
    @Deprecated
    default Character right() {
        return this.rightChar();
    }
    
    default ObjectCharPair<K> right(final char r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ObjectCharPair<K> right(final Character l) {
        return this.right((char)l);
    }
    
    default char secondChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character second() {
        return this.secondChar();
    }
    
    default ObjectCharPair<K> second(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default ObjectCharPair<K> second(final Character l) {
        return this.second((char)l);
    }
    
    default char valueChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character value() {
        return this.valueChar();
    }
    
    default ObjectCharPair<K> value(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default ObjectCharPair<K> value(final Character l) {
        return this.value((char)l);
    }
    
    default <K> ObjectCharPair<K> of(final K left, final char right) {
        return new ObjectCharImmutablePair<K>(left, right);
    }
    
    default <K> Comparator<ObjectCharPair<K>> lexComparator() {
        return (x, y) -> {
            final int t = ((Comparable)x.left()).compareTo(y.left());
            if (t != 0) {
                return t;
            }
            else {
                return Character.compare(x.rightChar(), y.rightChar());
            }
        };
    }
}
