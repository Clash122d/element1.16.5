// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SortedPair;

public interface CharCharSortedPair extends CharCharPair, SortedPair<Character>, Serializable
{
    default CharCharSortedPair of(final char left, final char right) {
        return CharCharImmutableSortedPair.of(left, right);
    }
    
    default boolean contains(final char e) {
        return e == this.leftChar() || e == this.rightChar();
    }
    
    @Deprecated
    default boolean contains(final Object o) {
        return o != null && this.contains((char)o);
    }
}
