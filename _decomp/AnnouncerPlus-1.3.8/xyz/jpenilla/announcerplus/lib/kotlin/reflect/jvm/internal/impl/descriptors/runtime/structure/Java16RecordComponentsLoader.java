// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Method;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

final class Java16RecordComponentsLoader
{
    @NotNull
    public static final Java16RecordComponentsLoader INSTANCE;
    @Nullable
    private static Cache _cache;
    
    private Java16RecordComponentsLoader() {
    }
    
    private final Cache buildCache(final Object recordComponent) {
        final Class classOfComponent = recordComponent.getClass();
        Cache cache;
        try {
            cache = new Cache(classOfComponent.getMethod("getType", (Class[])new Class[0]), classOfComponent.getMethod("getAccessor", (Class[])new Class[0]));
        }
        catch (final NoSuchMethodException e) {
            cache = new Cache(null, null);
        }
        return cache;
    }
    
    private final Cache initCache(final Object recordComponent) {
        Cache cache = Java16RecordComponentsLoader._cache;
        if (cache == null) {
            cache = (Java16RecordComponentsLoader._cache = this.buildCache(recordComponent));
        }
        return cache;
    }
    
    @Nullable
    public final Class<?> loadGetType(@NotNull final Object recordComponent) {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        final Cache cache = this.initCache(recordComponent);
        final Method getType2 = cache.getGetType();
        if (getType2 == null) {
            return null;
        }
        final Method getType = getType2;
        final Object invoke = getType.invoke(recordComponent, new Object[0]);
        Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class<?>)invoke;
    }
    
    @Nullable
    public final Method loadGetAccessor(@NotNull final Object recordComponent) {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        final Cache cache = this.initCache(recordComponent);
        final Method getAccessor = cache.getGetAccessor();
        if (getAccessor == null) {
            return null;
        }
        final Method getType = getAccessor;
        final Object invoke = getType.invoke(recordComponent, new Object[0]);
        Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method)invoke;
    }
    
    static {
        INSTANCE = new Java16RecordComponentsLoader();
    }
    
    public static final class Cache
    {
        @Nullable
        private final Method getType;
        @Nullable
        private final Method getAccessor;
        
        public Cache(@Nullable final Method getType, @Nullable final Method getAccessor) {
            this.getType = getType;
            this.getAccessor = getAccessor;
        }
        
        @Nullable
        public final Method getGetType() {
            return this.getType;
        }
        
        @Nullable
        public final Method getGetAccessor() {
            return this.getAccessor;
        }
    }
}
