// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import com.google.common.reflect.TypeToken;

final class AutoValue_Key<T> extends Key<T>
{
    private final TypeToken<T> typeToken;
    private final AnnotationWrapper annotationWrapper;
    
    AutoValue_Key(final TypeToken<T> typeToken, final AnnotationWrapper annotationWrapper) {
        if (typeToken == null) {
            throw new NullPointerException("Null typeToken");
        }
        this.typeToken = typeToken;
        if (annotationWrapper == null) {
            throw new NullPointerException("Null annotationWrapper");
        }
        this.annotationWrapper = annotationWrapper;
    }
    
    @Override
    public TypeToken<T> getTypeToken() {
        return this.typeToken;
    }
    
    @Override
    AnnotationWrapper getAnnotationWrapper() {
        return this.annotationWrapper;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Key) {
            final Key<?> that = (Key<?>)o;
            return this.typeToken.equals((Object)that.getTypeToken()) && this.annotationWrapper.equals(that.getAnnotationWrapper());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.typeToken.hashCode();
        h$ *= 1000003;
        h$ ^= this.annotationWrapper.hashCode();
        return h$;
    }
}
