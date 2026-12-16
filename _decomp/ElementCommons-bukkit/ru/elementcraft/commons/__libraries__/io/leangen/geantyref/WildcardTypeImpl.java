// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.util.Arrays;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

class WildcardTypeImpl implements WildcardType
{
    private final Type[] upperBounds;
    private final Type[] lowerBounds;
    
    WildcardTypeImpl(final Type[] upperBounds, final Type[] lowerBounds) {
        if (upperBounds.length == 0) {
            throw new IllegalArgumentException("There must be at least one upper bound. For an unbound wildcard, the upper bound must be Object");
        }
        this.upperBounds = upperBounds;
        this.lowerBounds = lowerBounds;
    }
    
    @Override
    public Type[] getUpperBounds() {
        return this.upperBounds.clone();
    }
    
    @Override
    public Type[] getLowerBounds() {
        return this.lowerBounds.clone();
    }
    
    @Override
    public boolean equals(final Object other) {
        if (!(other instanceof WildcardType)) {
            return false;
        }
        final WildcardType that = (WildcardType)other;
        return Arrays.equals(this.getLowerBounds(), that.getLowerBounds()) && Arrays.equals(this.getUpperBounds(), that.getUpperBounds());
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.getLowerBounds()) ^ Arrays.hashCode(this.getUpperBounds());
    }
    
    @Override
    public String toString() {
        if (this.lowerBounds.length > 0) {
            return "? super " + GenericTypeReflector.getTypeName(this.lowerBounds[0]);
        }
        if (this.upperBounds[0] == Object.class) {
            return "?";
        }
        return "? extends " + GenericTypeReflector.getTypeName(this.upperBounds[0]);
    }
}
