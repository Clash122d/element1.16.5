// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.util.Arrays;
import java.lang.reflect.Type;
import java.lang.annotation.Annotation;
import java.lang.reflect.WildcardType;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.AnnotatedWildcardType;

class AnnotatedWildcardTypeImpl extends AnnotatedTypeImpl implements AnnotatedWildcardType
{
    private AnnotatedType[] lowerBounds;
    private AnnotatedType[] upperBounds;
    
    AnnotatedWildcardTypeImpl(final WildcardType type, final Annotation[] annotations, AnnotatedType[] lowerBounds, AnnotatedType[] upperBounds) {
        super(type, annotations);
        if (lowerBounds == null || lowerBounds.length == 0) {
            lowerBounds = new AnnotatedType[0];
        }
        if (upperBounds == null || upperBounds.length == 0) {
            upperBounds = new AnnotatedType[] { GenericTypeReflector.annotate(Object.class) };
        }
        validateBounds(type, lowerBounds, upperBounds);
        this.lowerBounds = lowerBounds;
        this.upperBounds = upperBounds;
    }
    
    @Override
    public AnnotatedType[] getAnnotatedLowerBounds() {
        return this.lowerBounds;
    }
    
    @Override
    public AnnotatedType[] getAnnotatedUpperBounds() {
        return this.upperBounds;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof AnnotatedWildcardType && super.equals(other) && GenericTypeReflector.typeArraysEqual(this.lowerBounds, ((AnnotatedWildcardType)other).getAnnotatedLowerBounds()) && GenericTypeReflector.typeArraysEqual(this.upperBounds, ((AnnotatedWildcardType)other).getAnnotatedUpperBounds());
    }
    
    @Override
    public int hashCode() {
        return 127 * super.hashCode() ^ GenericTypeReflector.hashCode(this.lowerBounds) + GenericTypeReflector.hashCode(this.upperBounds);
    }
    
    @Override
    public String toString() {
        if (this.lowerBounds.length > 0) {
            return this.annotationsString() + "? super " + this.typesString(this.lowerBounds);
        }
        if (this.upperBounds.length == 0 || this.upperBounds[0].getType() == Object.class) {
            return this.annotationsString() + "?";
        }
        return this.annotationsString() + "? extends " + this.typesString(this.upperBounds);
    }
    
    private static void validateBounds(final WildcardType type, final AnnotatedType[] lowerBounds, final AnnotatedType[] upperBounds) {
        if (type.getLowerBounds().length != lowerBounds.length) {
            throw new IllegalArgumentException("Incompatible lower bounds " + Arrays.toString(lowerBounds) + " for type " + type.toString());
        }
        if (type.getUpperBounds().length != upperBounds.length) {
            throw new IllegalArgumentException("Incompatible upper bounds " + Arrays.toString(upperBounds) + " for type " + type.toString());
        }
        for (int i = 0; i < type.getLowerBounds().length; ++i) {
            if (GenericTypeReflector.erase(type.getLowerBounds()[i]) != GenericTypeReflector.erase(lowerBounds[i].getType())) {
                throw new IllegalArgumentException("Bound " + lowerBounds[i].getType() + " incompatible with " + type.getLowerBounds()[i] + " in type " + type.toString());
            }
        }
        for (int i = 0; i < type.getUpperBounds().length; ++i) {
            if (GenericTypeReflector.erase(type.getUpperBounds()[i]) != GenericTypeReflector.erase(upperBounds[i].getType())) {
                throw new IllegalArgumentException("Bound " + upperBounds[i].getType() + " incompatible with " + type.getUpperBounds()[i] + " in type " + type.toString());
            }
        }
    }
}
