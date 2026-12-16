// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.leangen.geantyref;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.AnnotatedArrayType;

class AnnotatedArrayTypeImpl extends AnnotatedTypeImpl implements AnnotatedArrayType
{
    private final AnnotatedType componentType;
    
    AnnotatedArrayTypeImpl(final Type type, final Annotation[] annotations, final AnnotatedType componentType) {
        super(type, annotations);
        this.componentType = componentType;
    }
    
    static AnnotatedArrayType createArrayType(final AnnotatedType componentType, final Annotation[] annotations) {
        return new AnnotatedArrayTypeImpl(GenericArrayTypeImpl.createArrayType(componentType.getType()), annotations, componentType);
    }
    
    @Override
    public AnnotatedType getAnnotatedGenericComponentType() {
        return this.componentType;
    }
    
    @Override
    public boolean equals(final Object other) {
        return this == other || (other instanceof AnnotatedArrayType && super.equals(other) && this.componentType.equals(((AnnotatedArrayType)other).getAnnotatedGenericComponentType()));
    }
    
    @Override
    public int hashCode() {
        return 127 * super.hashCode() ^ this.componentType.hashCode();
    }
    
    @Override
    public String toString() {
        return this.componentType.toString() + " " + this.annotationsString() + "[]";
    }
}
