// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.lang.reflect.Type;
import java.lang.annotation.Annotation;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.AnnotatedTypeVariable;

class AnnotatedTypeVariableImpl extends AnnotatedTypeImpl implements AnnotatedTypeVariable
{
    private AnnotatedType[] annotatedBounds;
    
    AnnotatedTypeVariableImpl(final TypeVariable<?> type) {
        this(type, type.getAnnotations());
    }
    
    AnnotatedTypeVariableImpl(final TypeVariable<?> type, final Annotation[] annotations) {
        super(type, annotations);
        AnnotatedType[] annotatedBounds = type.getAnnotatedBounds();
        if (annotatedBounds == null || annotatedBounds.length == 0) {
            annotatedBounds = new AnnotatedType[0];
        }
        this.annotatedBounds = annotatedBounds;
    }
    
    void init(final AnnotatedType[] annotatedBounds) {
        this.type = new TypeVariableImpl<Object>((TypeVariable<?>)this.type, this.getAnnotations(), annotatedBounds);
        this.annotatedBounds = annotatedBounds;
    }
    
    @Override
    public AnnotatedType[] getAnnotatedBounds() {
        return this.annotatedBounds.clone();
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof AnnotatedTypeVariable && super.equals(other);
    }
    
    @Override
    public String toString() {
        return this.annotationsString() + ((TypeVariable)this.type).getName();
    }
}
