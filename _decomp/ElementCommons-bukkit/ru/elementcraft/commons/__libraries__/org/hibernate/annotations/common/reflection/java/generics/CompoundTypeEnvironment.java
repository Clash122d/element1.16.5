// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.lang.reflect.Type;

public final class CompoundTypeEnvironment implements TypeEnvironment
{
    private final TypeEnvironment f;
    private final TypeEnvironment g;
    private final int hashCode;
    
    public static TypeEnvironment create(final TypeEnvironment f, final TypeEnvironment g) {
        if (g == IdentityTypeEnvironment.INSTANCE) {
            return f;
        }
        if (f == IdentityTypeEnvironment.INSTANCE) {
            return g;
        }
        return new CompoundTypeEnvironment(f, g);
    }
    
    private CompoundTypeEnvironment(final TypeEnvironment f, final TypeEnvironment g) {
        this.f = f;
        this.g = g;
        this.hashCode = doHashCode(f, g);
    }
    
    @Override
    public Type bind(final Type type) {
        return this.f.bind(this.g.bind(type));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CompoundTypeEnvironment)) {
            return false;
        }
        final CompoundTypeEnvironment that = (CompoundTypeEnvironment)o;
        return !this.differentHashCode(that) && this.f.equals(that.f) && this.g.equals(that.g);
    }
    
    private boolean differentHashCode(final CompoundTypeEnvironment that) {
        return this.hashCode != that.hashCode;
    }
    
    private static int doHashCode(final TypeEnvironment f, final TypeEnvironment g) {
        int result = f.hashCode();
        result = 29 * result + g.hashCode();
        return result;
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @Override
    public String toString() {
        return this.f.toString() + "(" + this.g.toString();
    }
}
