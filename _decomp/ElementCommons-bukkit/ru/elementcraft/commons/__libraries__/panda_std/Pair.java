// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

import java.util.Objects;

public class Pair<A, B>
{
    protected final A first;
    protected final B second;
    
    public Pair(final A first, final B second) {
        this.first = first;
        this.second = second;
    }
    
    public static <A, B> Pair<A, B> of(final A first, final B second) {
        return new Pair<A, B>(first, second);
    }
    
    public <C> Triple<A, B, C> add(final C third) {
        return Triple.of(this.first, this.second, third);
    }
    
    public <R> Pair<R, B> withFirst(final R newValue) {
        return new Pair<R, B>(newValue, this.second);
    }
    
    public <R> Pair<A, R> withSecond(final R newValue) {
        return new Pair<A, R>(this.first, newValue);
    }
    
    public A getFirst() {
        return this.first;
    }
    
    public B getSecond() {
        return this.second;
    }
    
    @Override
    public boolean equals(final Object to) {
        if (this == to) {
            return true;
        }
        if (to == null || this.getClass() != to.getClass()) {
            return false;
        }
        final Pair<?, ?> pair = (Pair<?, ?>)to;
        return Objects.equals(this.first, pair.first) && Objects.equals(this.second, pair.second);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.first, this.second);
    }
    
    @Override
    public String toString() {
        return "['" + this.first + "', '" + this.second + "']";
    }
}
