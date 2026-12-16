// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Method;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

final class Java16SealedRecordLoader
{
    @NotNull
    public static final Java16SealedRecordLoader INSTANCE;
    @Nullable
    private static Cache _cache;
    
    private Java16SealedRecordLoader() {
    }
    
    private final Cache buildCache() {
        final Class clazz = Class.class;
        Cache cache;
        try {
            cache = new Cache(clazz.getMethod("isSealed", (Class[])new Class[0]), clazz.getMethod("getPermittedSubclasses", (Class[])new Class[0]), clazz.getMethod("isRecord", (Class[])new Class[0]), clazz.getMethod("getRecordComponents", (Class[])new Class[0]));
        }
        catch (final NoSuchMethodException e) {
            cache = new Cache(null, null, null, null);
        }
        return cache;
    }
    
    private final Cache initCache() {
        Cache cache = Java16SealedRecordLoader._cache;
        if (cache == null) {
            cache = (Java16SealedRecordLoader._cache = this.buildCache());
        }
        return cache;
    }
    
    @Nullable
    public final Boolean loadIsSealed(@NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        final Cache cache = this.initCache();
        final Method sealed = cache.isSealed();
        if (sealed == null) {
            return null;
        }
        final Method isSealed = sealed;
        final Object invoke = isSealed.invoke(clazz, new Object[0]);
        Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean)invoke;
    }
    
    @Nullable
    public final Class<?>[] loadGetPermittedSubclasses(@NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        final Cache cache = this.initCache();
        final Method getPermittedSubclasses2 = cache.getGetPermittedSubclasses();
        if (getPermittedSubclasses2 == null) {
            return null;
        }
        final Method getPermittedSubclasses = getPermittedSubclasses2;
        final Object invoke = getPermittedSubclasses.invoke(clazz, new Object[0]);
        Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class<?>[])invoke;
    }
    
    @Nullable
    public final Boolean loadIsRecord(@NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        final Cache cache = this.initCache();
        final Method record = cache.isRecord();
        if (record == null) {
            return null;
        }
        final Method isRecord = record;
        final Object invoke = isRecord.invoke(clazz, new Object[0]);
        Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean)invoke;
    }
    
    @Nullable
    public final Object[] loadGetRecordComponents(@NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        final Cache cache = this.initCache();
        final Method getRecordComponents2 = cache.getGetRecordComponents();
        if (getRecordComponents2 == null) {
            return null;
        }
        final Method getRecordComponents = getRecordComponents2;
        return (Object[])getRecordComponents.invoke(clazz, new Object[0]);
    }
    
    static {
        INSTANCE = new Java16SealedRecordLoader();
    }
    
    public static final class Cache
    {
        @Nullable
        private final Method isSealed;
        @Nullable
        private final Method getPermittedSubclasses;
        @Nullable
        private final Method isRecord;
        @Nullable
        private final Method getRecordComponents;
        
        public Cache(@Nullable final Method isSealed, @Nullable final Method getPermittedSubclasses, @Nullable final Method isRecord, @Nullable final Method getRecordComponents) {
            this.isSealed = isSealed;
            this.getPermittedSubclasses = getPermittedSubclasses;
            this.isRecord = isRecord;
            this.getRecordComponents = getRecordComponents;
        }
        
        @Nullable
        public final Method isSealed() {
            return this.isSealed;
        }
        
        @Nullable
        public final Method getGetPermittedSubclasses() {
            return this.getPermittedSubclasses;
        }
        
        @Nullable
        public final Method isRecord() {
            return this.isRecord;
        }
        
        @Nullable
        public final Method getGetRecordComponents() {
            return this.getRecordComponents;
        }
    }
}
