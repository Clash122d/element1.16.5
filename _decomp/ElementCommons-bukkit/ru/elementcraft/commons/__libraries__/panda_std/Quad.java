// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

import java.util.Objects;

public class Quad<A, B, C, D>
{
    private final A first;
    private final B second;
    private final C third;
    private final D fourth;
    
    public Quad(final A first, final B second, final C third, final D fourth) {
        this.first = first;
        this.second = second;
        this.third = third;
        this.fourth = fourth;
    }
    
    public static <A, C, B, D> Quad<A, B, C, D> of(final A first, final B second, final C third, final D fourth) {
        return new Quad<A, B, C, D>(first, second, third, fourth);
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
    
    public D getFourth() {
        return this.fourth;
    }
    
    @Override
    public boolean equals(final Object to) {
        if (this == to) {
            return true;
        }
        if (to == null || this.getClass() != to.getClass()) {
            return false;
        }
        final Quad<?, ?, ?, ?> quad = (Quad<?, ?, ?, ?>)to;
        return Objects.equals(this.first, quad.first) && Objects.equals(this.second, quad.second) && Objects.equals(this.third, quad.third) && Objects.equals(this.fourth, quad.fourth);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.first, this.second, this.third, this.fourth);
    }
    
    @Override
    public String toString() {
        return "['" + this.first + "', '" + this.second + "', '" + this.third + "', '" + this.fourth + "']";
    }
}
