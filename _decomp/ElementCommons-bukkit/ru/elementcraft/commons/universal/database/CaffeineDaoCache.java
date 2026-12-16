// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.database;

import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Scheduler;
import java.time.Duration;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmOverloads;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Cache;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import java.util.function.Function;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00008
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010%
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0012
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004\u0018\u00002\u00020\u0001B?\b\u0007\u00124\b\u0002\u0010\u0002\u001a.\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\f\u001a\u00020\r"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0
                                                   H\u0016J0\u0010\u0010\u001a\u0002H\u000e"\u0004\b\u0000\u0010\u000e"\u0004\b\u0001\u0010\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0
                                                   2\u0006\u0010\u0012\u001a\u0002H\u0011H\u0096\u0002¢\u0006\u0002\u0010\u0013J7\u0010\u0014\u001a\u00020\r"\u0004\b\u0000\u0010\u000e"\u0004\b\u0001\u0010\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0
                                                   2\u0006\u0010\u0012\u001a\u0002H\u00112\u0006\u0010\u0015\u001a\u0002H\u000eH\u0016¢\u0006\u0002\u0010\u0016J/\u0010\u0017\u001a\u00020\r"\u0004\b\u0000\u0010\u000e"\u0004\b\u0001\u0010\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0
                                                   2\u0006\u0010\u0012\u001a\u0002H\u0011H\u0016¢\u0006\u0002\u0010\u0018J7\u0010\u0019\u001a\u0002H\u000e"\u0004\b\u0000\u0010\u000e"\u0004\b\u0001\u0010\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0
                                                   2\u0006\u0010\u001a\u001a\u0002H\u00112\u0006\u0010\u001b\u001a\u0002H\u0011H\u0016¢\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u00020\r"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0
                                                   H\u0016J\b\u0010\u001e\u001a\u00020\rH\u0016J\u001c\u0010\u001f\u001a\u00020 "\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0
                                                   H\u0016J\b\u0010!\u001a\u00020 H\u0016J \u0010"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b2
                                                   \u0010#\u001a\u0006\u0012\u0002\b\u00030
                                                   H\u0002R:\u0010\u0002\u001a.\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R*\u0010\b\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030
                                                   \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b0	X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006$""" }, d2 = { "Lru/elementcraft/commons/universal/database/CaffeineDaoCache;", "Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/ObjectCache;", "cacheBuilder", "Ljava/util/function/Function;", "Lru/elementcraft/commons/__libraries__/com/github/benmanes/caffeine/cache/Caffeine;", "", "<init>", "(Ljava/util/function/Function;)V", "cacheMap", "", "Ljava/lang/Class;", "Lru/elementcraft/commons/__libraries__/com/github/benmanes/caffeine/cache/Cache;", "registerClass", "", "T", "aClass", "get", "ID", "id", "(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "put", "t", "(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)V", "remove", "(Ljava/lang/Class;Ljava/lang/Object;)V", "updateId", "oldId", "newId", "(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "clear", "clearAll", "size", "", "sizeAll", "getCache", "clazz", "universal" })
@SourceDebugExtension({ """
                        SMAP
                        CaffeineDaoCache.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CaffeineDaoCache.kt
                        ru/elementcraft/commons/universal/database/CaffeineDaoCache
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,68:1
                        1863#2,2:69
                        *S KotlinDebug
                        *F
                        + 1 CaffeineDaoCache.kt
                        ru/elementcraft/commons/universal/database/CaffeineDaoCache
                        *L
                        49#1:69,2
                        *E
                        """ })
public final class CaffeineDaoCache implements ObjectCache
{
    @NotNull
    private final Function<Caffeine<Object, Object>, Caffeine<Object, Object>> cacheBuilder;
    @NotNull
    private final Map<Class<?>, Cache<Object, Object>> cacheMap;
    
    @JvmOverloads
    public CaffeineDaoCache(@NotNull final Function<Caffeine<Object, Object>, Caffeine<Object, Object>> cacheBuilder) {
        Intrinsics.checkNotNullParameter(cacheBuilder, "cacheBuilder");
        this.cacheBuilder = cacheBuilder;
        final Object2ObjectMap<Object, Object> synchronize = FastMap.synchronize(FastMap.newMap());
        Intrinsics.checkNotNullExpressionValue(synchronize, "synchronize(...)");
        this.cacheMap = (Map<Class<?>, Cache<Object, Object>>)synchronize;
    }
    
    @Override
    public <T> void registerClass(@NotNull final Class<T> aClass) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        this.getCache(aClass);
    }
    
    @Override
    public <T, ID> T get(@NotNull final Class<T> aClass, final ID id) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        return (T)this.getCache(aClass).getIfPresent(id);
    }
    
    @Override
    public <T, ID> void put(@NotNull final Class<T> aClass, final ID id, final T t) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        this.getCache(aClass).put(id, t);
    }
    
    @Override
    public <T, ID> void remove(@NotNull final Class<T> aClass, final ID id) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        this.getCache(aClass).invalidate(id);
    }
    
    @Override
    public <T, ID> T updateId(@NotNull final Class<T> aClass, final ID oldId, final ID newId) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        final Object previousValue = this.get(aClass, oldId);
        this.remove(aClass, oldId);
        this.put((Class<Object>)aClass, newId, previousValue);
        return (T)previousValue;
    }
    
    @Override
    public <T> void clear(@NotNull final Class<T> aClass) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        this.getCache(aClass).invalidateAll();
    }
    
    @Override
    public void clearAll() {
        final Iterable $this$forEach$iv = this.cacheMap.keySet();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Class it = (Class)element$iv;
            final int n = 0;
            this.clear((Class<Object>)it);
        }
    }
    
    @Override
    public <T> int size(@NotNull final Class<T> aClass) {
        Intrinsics.checkNotNullParameter(aClass, "aClass");
        return RangesKt___RangesKt.coerceAtMost((int)this.getCache(aClass).estimatedSize(), Integer.MAX_VALUE);
    }
    
    @Override
    public int sizeAll() {
        return this.cacheMap.keySet().stream().mapToInt(CaffeineDaoCache::sizeAll$lambda$3).sum();
    }
    
    private final Cache<Object, Object> getCache(final Class<?> clazz) {
        final Cache<Object, Object> computeIfAbsent = this.cacheMap.computeIfAbsent(clazz, CaffeineDaoCache::getCache$lambda$5);
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        return computeIfAbsent;
    }
    
    @JvmOverloads
    public CaffeineDaoCache() {
        this(null, 1, null);
    }
    
    private static final Caffeine _init_$lambda$0(final Caffeine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.maximumSize(5000L).expireAfterWrite(Duration.ofMinutes(5L)).scheduler(Scheduler.systemScheduler());
    }
    
    private static final int sizeAll$lambda$2(final CaffeineDaoCache this$0, final Class it) {
        Intrinsics.checkNotNull(it);
        return this$0.size((Class<Object>)it);
    }
    
    private static final int sizeAll$lambda$3(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0).intValue();
    }
    
    private static final Cache getCache$lambda$4(final CaffeineDaoCache this$0, final Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.cacheBuilder.apply(Caffeine.newBuilder()).build();
    }
    
    private static final Cache getCache$lambda$5(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
}
