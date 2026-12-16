// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class TypeToken<T>
{
    private final Type rawType;
    
    public TypeToken() {
        this.rawType = getSuperclassTypeParameter(this.getClass());
    }
    
    public Type getRawType() {
        return this.rawType;
    }
    
    private static Type getSuperclassTypeParameter(final Class<?> subclass) {
        final Type superclass = subclass.getGenericSuperclass();
        if (superclass instanceof Class) {
            throw new RuntimeException("Type parameter not found");
        }
        final ParameterizedType parameterized = (ParameterizedType)superclass;
        return parameterized.getActualTypeArguments()[0];
    }
}
