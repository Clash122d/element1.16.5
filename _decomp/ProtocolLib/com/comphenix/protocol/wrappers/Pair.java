// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.util.Objects;

public class Pair<A, B>
{
    private A first;
    private B second;
    
    public Pair(final A first, final B second) {
        this.first = first;
        this.second = second;
    }
    
    public A getFirst() {
        return this.first;
    }
    
    public B getSecond() {
        return this.second;
    }
    
    public void setFirst(final A first) {
        this.first = first;
    }
    
    public void setSecond(final B second) {
        this.second = second;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Pair<?, ?> pair = (Pair<?, ?>)o;
        return Objects.equals(this.first, pair.first) && Objects.equals(this.second, pair.second);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.first, this.second);
    }
}
