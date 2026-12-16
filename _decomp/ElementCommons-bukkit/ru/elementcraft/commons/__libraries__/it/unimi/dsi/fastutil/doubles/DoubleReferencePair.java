// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface DoubleReferencePair<V> extends Pair<Double, V>
{
    double leftDouble();
    
    @Deprecated
    default Double left() {
        return this.leftDouble();
    }
    
    default DoubleReferencePair<V> left(final double l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleReferencePair<V> left(final Double l) {
        return this.left((double)l);
    }
    
    default double firstDouble() {
        return this.leftDouble();
    }
    
    @Deprecated
    default Double first() {
        return this.firstDouble();
    }
    
    default DoubleReferencePair<V> first(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleReferencePair<V> first(final Double l) {
        return this.first((double)l);
    }
    
    default double keyDouble() {
        return this.firstDouble();
    }
    
    @Deprecated
    default Double key() {
        return this.keyDouble();
    }
    
    default DoubleReferencePair<V> key(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleReferencePair<V> key(final Double l) {
        return this.key((double)l);
    }
    
    default <V> DoubleReferencePair<V> of(final double left, final V right) {
        return new DoubleReferenceImmutablePair<V>(left, right);
    }
}
