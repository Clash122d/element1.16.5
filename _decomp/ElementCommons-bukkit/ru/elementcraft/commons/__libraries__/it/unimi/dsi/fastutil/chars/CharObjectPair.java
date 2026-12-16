// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface CharObjectPair<V> extends Pair<Character, V>
{
    char leftChar();
    
    @Deprecated
    default Character left() {
        return this.leftChar();
    }
    
    default CharObjectPair<V> left(final char l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharObjectPair<V> left(final Character l) {
        return this.left((char)l);
    }
    
    default char firstChar() {
        return this.leftChar();
    }
    
    @Deprecated
    default Character first() {
        return this.firstChar();
    }
    
    default CharObjectPair<V> first(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharObjectPair<V> first(final Character l) {
        return this.first((char)l);
    }
    
    default char keyChar() {
        return this.firstChar();
    }
    
    @Deprecated
    default Character key() {
        return this.keyChar();
    }
    
    default CharObjectPair<V> key(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharObjectPair<V> key(final Character l) {
        return this.key((char)l);
    }
    
    default <V> CharObjectPair<V> of(final char left, final V right) {
        return new CharObjectImmutablePair<V>(left, right);
    }
    
    default <V> Comparator<CharObjectPair<V>> lexComparator() {
        return (x, y) -> {
            final int t = Character.compare(x.leftChar(), y.leftChar());
            if (t != 0) {
                return t;
            }
            else {
                return ((Comparable)x.right()).compareTo(y.right());
            }
        };
    }
}
