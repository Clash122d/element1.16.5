// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.Objects;

public class Pair<T, U>
{
    private final T first;
    private final U second;
    
    public Pair(final T first, final U second) {
        this.first = first;
        this.second = second;
    }
    
    public T getFirst() {
        return this.first;
    }
    
    public U getSecond() {
        return this.second;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getFirst(), this.getSecond());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Pair)) {
            return false;
        }
        final Pair<?, ?> that = (Pair<?, ?>)o;
        return Objects.equals(this.getFirst(), that.getFirst()) && Objects.equals(this.getSecond(), that.getSecond());
    }
    
    @Override
    public String toString() {
        return "{" + this.getFirst() + ", " + this.getSecond() + "}";
    }
}
