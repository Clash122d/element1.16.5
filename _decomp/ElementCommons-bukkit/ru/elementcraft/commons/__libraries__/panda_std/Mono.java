// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

import java.util.Objects;

public class Mono<A>
{
    protected final A first;
    
    public Mono(final A first) {
        this.first = first;
    }
    
    public static <A> Mono<A> of(final A first) {
        return new Mono<A>(first);
    }
    
    public <B> Pair<A, B> add(final B second) {
        return Pair.of(this.first, second);
    }
    
    public A getFirst() {
        return this.first;
    }
    
    @Override
    public boolean equals(final Object to) {
        if (this == to) {
            return true;
        }
        if (to == null || this.getClass() != to.getClass()) {
            return false;
        }
        final Mono<?> toMono = (Mono<?>)to;
        return Objects.equals(this.first, toMono.first);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.first);
    }
    
    @Override
    public String toString() {
        return "['" + this.first + "']";
    }
}
