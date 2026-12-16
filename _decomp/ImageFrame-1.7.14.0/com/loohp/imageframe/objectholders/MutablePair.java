// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public class MutablePair<F, S>
{
    private F first;
    private S second;
    
    public MutablePair(final F first, final S second) {
        this.first = first;
        this.second = second;
    }
    
    public void setFirst(final F first) {
        this.first = first;
    }
    
    public void setSecond(final S second) {
        this.second = second;
    }
    
    public F getFirst() {
        return this.first;
    }
    
    public S getSecond() {
        return this.second;
    }
    
    public <T> T product(final BiFunction<F, S, T> function) {
        return function.apply(this.first, this.second);
    }
    
    public void consume(final BiConsumer<F, S> consumer) {
        consumer.accept(this.first, this.second);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MutablePair<?, ?> that = (MutablePair<?, ?>)o;
        return Objects.equals(this.first, that.first) && Objects.equals(this.second, that.second);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.first, this.second);
    }
}
