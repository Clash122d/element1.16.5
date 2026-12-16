// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.AnnotatedType;

public abstract class TypeToken<T>
{
    private final AnnotatedType type;
    
    protected TypeToken() {
        this.type = this.extractType();
    }
    
    private TypeToken(final AnnotatedType type) {
        this.type = type;
    }
    
    public static <T> TypeToken<T> get(final Class<T> type) {
        return new TypeToken<T>(GenericTypeReflector.annotate(type)) {};
    }
    
    public static TypeToken<?> get(final Type type) {
        return new TypeToken<Object>(GenericTypeReflector.annotate(type)) {};
    }
    
    public Type getType() {
        return this.type.getType();
    }
    
    public AnnotatedType getAnnotatedType() {
        return this.type;
    }
    
    public AnnotatedType getCanonicalType() {
        return GenericTypeReflector.toCanonical(this.type);
    }
    
    private AnnotatedType extractType() {
        final AnnotatedType t = this.getClass().getAnnotatedSuperclass();
        if (!(t instanceof AnnotatedParameterizedType)) {
            throw new RuntimeException("Invalid TypeToken; must specify type parameters");
        }
        final AnnotatedParameterizedType pt = (AnnotatedParameterizedType)t;
        if (((ParameterizedType)pt.getType()).getRawType() != TypeToken.class) {
            throw new RuntimeException("Invalid TypeToken; must directly extend TypeToken");
        }
        return pt.getAnnotatedActualTypeArguments()[0];
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof TypeToken && GenericTypeReflector.equals(this.type, ((TypeToken)obj).type);
    }
    
    @Override
    public int hashCode() {
        return this.type.hashCode();
    }
}
