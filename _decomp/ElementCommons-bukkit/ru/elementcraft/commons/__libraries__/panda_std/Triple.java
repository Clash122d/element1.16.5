// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

import java.util.Objects;

public class Triple<A, B, C>
{
    private final A first;
    private final B second;
    private final C third;
    
    public Triple(final A first, final B second, final C third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }
    
    public static <A, C, B> Triple<A, B, C> of(final A first, final B second, final C third) {
        return new Triple<A, B, C>(first, second, third);
    }
    
    public <D> Quad<A, B, C, D> add(final D fourth) {
        return Quad.of(this.first, this.second, this.third, fourth);
    }
    
    public A getFirst() {
        return this.first;
    }
    
    public B getSecond() {
        return this.second;
    }
    
    public C getThird() {
        return this.third;
    }
    
    @Override
    public boolean equals(final Object to) {
        if (this == to) {
            return true;
        }
        if (to == null || this.getClass() != to.getClass()) {
            return false;
        }
        final Triple<?, ?, ?> triple = (Triple<?, ?, ?>)to;
        return Objects.equals(this.first, triple.first) && Objects.equals(this.second, triple.second) && Objects.equals(this.third, triple.third);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.first, this.second, this.third);
    }
    
    @Override
    public String toString() {
        return "['" + this.first + "', '" + this.second + "', '" + this.third + "']";
    }
}
