// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.leangen.geantyref;

import java.lang.reflect.Type;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.AnnotatedParameterizedType;

class AnnotatedParameterizedTypeImpl extends AnnotatedTypeImpl implements AnnotatedParameterizedType
{
    private final AnnotatedType[] typeArguments;
    
    AnnotatedParameterizedTypeImpl(final ParameterizedType rawType, final Annotation[] annotations, final AnnotatedType[] typeArguments) {
        super(rawType, annotations);
        this.typeArguments = typeArguments;
    }
    
    @Override
    public AnnotatedType[] getAnnotatedActualTypeArguments() {
        return this.typeArguments;
    }
    
    @Override
    public boolean equals(final Object other) {
        return this == other || (other instanceof AnnotatedParameterizedType && super.equals(other) && GenericTypeReflector.typeArraysEqual(this.typeArguments, ((AnnotatedParameterizedType)other).getAnnotatedActualTypeArguments()));
    }
    
    @Override
    public int hashCode() {
        return 127 * super.hashCode() ^ GenericTypeReflector.hashCode(this.typeArguments);
    }
    
    @Override
    public String toString() {
        final ParameterizedType rawType = (ParameterizedType)this.type;
        String rawName = GenericTypeReflector.getTypeName(rawType.getRawType());
        final StringBuilder typeName = new StringBuilder();
        if (rawType.getOwnerType() != null) {
            typeName.append(GenericTypeReflector.getTypeName(rawType.getOwnerType())).append('$');
            final String prefix = (rawType.getOwnerType() instanceof ParameterizedType) ? (((Class)((ParameterizedType)rawType.getOwnerType()).getRawType()).getName() + '$') : (((Class)rawType.getOwnerType()).getName() + '$');
            if (rawName.startsWith(prefix)) {
                rawName = rawName.substring(prefix.length());
            }
        }
        typeName.append(rawName);
        return this.annotationsString() + (Object)typeName + "<" + this.typesString(this.typeArguments) + ">";
    }
}
