// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface LongCharPair extends Pair<Long, Character>
{
    long leftLong();
    
    @Deprecated
    default Long left() {
        return this.leftLong();
    }
    
    default LongCharPair left(final long l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongCharPair left(final Long l) {
        return this.left((long)l);
    }
    
    default long firstLong() {
        return this.leftLong();
    }
    
    @Deprecated
    default Long first() {
        return this.firstLong();
    }
    
    default LongCharPair first(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongCharPair first(final Long l) {
        return this.first((long)l);
    }
    
    default long keyLong() {
        return this.firstLong();
    }
    
    @Deprecated
    default Long key() {
        return this.keyLong();
    }
    
    default LongCharPair key(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongCharPair key(final Long l) {
        return this.key((long)l);
    }
    
    char rightChar();
    
    @Deprecated
    default Character right() {
        return this.rightChar();
    }
    
    default LongCharPair right(final char r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongCharPair right(final Character l) {
        return this.right((char)l);
    }
    
    default char secondChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character second() {
        return this.secondChar();
    }
    
    default LongCharPair second(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongCharPair second(final Character l) {
        return this.second((char)l);
    }
    
    default char valueChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character value() {
        return this.valueChar();
    }
    
    default LongCharPair value(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongCharPair value(final Character l) {
        return this.value((char)l);
    }
    
    default LongCharPair of(final long left, final char right) {
        return new LongCharImmutablePair(left, right);
    }
    
    default Comparator<LongCharPair> lexComparator() {
        return (x, y) -> {
            final int t = Long.compare(x.leftLong(), y.leftLong());
            if (t != 0) {
                return t;
            }
            else {
                return Character.compare(x.rightChar(), y.rightChar());
            }
        };
    }
}
