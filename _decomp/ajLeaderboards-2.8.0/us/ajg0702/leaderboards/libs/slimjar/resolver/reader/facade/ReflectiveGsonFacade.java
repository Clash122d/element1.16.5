// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade;

import java.lang.reflect.Type;
import java.io.InputStreamReader;
import java.lang.reflect.Method;

public final class ReflectiveGsonFacade implements GsonFacade
{
    private final Object gson;
    private final Method gsonFromJsonMethod;
    private final Method gsonFromJsonTypeMethod;
    private final Method canonicalizeMethod;
    
    ReflectiveGsonFacade(final Object gson, final Method gsonFromJsonMethod, final Method gsonFromJsonTypeMethod, final Method canonicalizeMethod) {
        this.gson = gson;
        this.gsonFromJsonMethod = gsonFromJsonMethod;
        this.gsonFromJsonTypeMethod = gsonFromJsonTypeMethod;
        this.canonicalizeMethod = canonicalizeMethod;
    }
    
    @Override
    public <T> T fromJson(final InputStreamReader reader, final Class<T> clazz) throws ReflectiveOperationException {
        final Object result = this.gsonFromJsonMethod.invoke(this.gson, reader, clazz);
        if (clazz.isAssignableFrom(result.getClass())) {
            return (T)result;
        }
        throw new AssertionError((Object)"Gson returned wrong type!");
    }
    
    @Override
    public <T> T fromJson(final InputStreamReader reader, final Type rawType) throws ReflectiveOperationException {
        final Object canonicalizedType = this.canonicalizeMethod.invoke(null, rawType);
        final Object result = this.gsonFromJsonTypeMethod.invoke(this.gson, reader, canonicalizedType);
        return (T)result;
    }
}
