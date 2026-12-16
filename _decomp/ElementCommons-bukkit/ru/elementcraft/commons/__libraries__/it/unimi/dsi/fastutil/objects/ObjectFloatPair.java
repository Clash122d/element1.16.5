// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ObjectFloatPair<K> extends Pair<K, Float>
{
    float rightFloat();
    
    @Deprecated
    default Float right() {
        return this.rightFloat();
    }
    
    default ObjectFloatPair<K> right(final float r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ObjectFloatPair<K> right(final Float l) {
        return this.right((float)l);
    }
    
    default float secondFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float second() {
        return this.secondFloat();
    }
    
    default ObjectFloatPair<K> second(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default ObjectFloatPair<K> second(final Float l) {
        return this.second((float)l);
    }
    
    default float valueFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float value() {
        return this.valueFloat();
    }
    
    default ObjectFloatPair<K> value(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default ObjectFloatPair<K> value(final Float l) {
        return this.value((float)l);
    }
    
    default <K> ObjectFloatPair<K> of(final K left, final float right) {
        return new ObjectFloatImmutablePair<K>(left, right);
    }
    
    default <K> Comparator<ObjectFloatPair<K>> lexComparator() {
        return (x, y) -> {
            final int t = ((Comparable)x.left()).compareTo(y.left());
            if (t != 0) {
                return t;
            }
            else {
                return Float.compare(x.rightFloat(), y.rightFloat());
            }
        };
    }
}
