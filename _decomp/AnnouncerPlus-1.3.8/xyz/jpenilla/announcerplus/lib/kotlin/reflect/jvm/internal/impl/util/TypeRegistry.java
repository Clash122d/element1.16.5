// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.ConcurrentHashMap;

public abstract class TypeRegistry<K, V>
{
    @NotNull
    private final ConcurrentHashMap<String, Integer> idPerType;
    @NotNull
    private final AtomicInteger idCounter;
    
    public TypeRegistry() {
        this.idPerType = new ConcurrentHashMap<String, Integer>();
        this.idCounter = new AtomicInteger(0);
    }
    
    @NotNull
    public final <T extends V, KK extends K> NullableArrayMapAccessor<K, V, T> generateNullableAccessor(@NotNull final KClass<KK> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        return new NullableArrayMapAccessor<K, V, T>(this.getId(kClass));
    }
    
    public final <T extends K> int getId(@NotNull final KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        final String qualifiedName = kClass.getQualifiedName();
        Intrinsics.checkNotNull(qualifiedName);
        return this.getId(qualifiedName);
    }
    
    public final int getId(@NotNull final String keyQualifiedName) {
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        return this.customComputeIfAbsent(this.idPerType, keyQualifiedName, new TypeRegistry$$Lambda$0(this));
    }
    
    public abstract int customComputeIfAbsent(@NotNull final ConcurrentHashMap<String, Integer> p0, @NotNull final String p1, @NotNull final Function1<? super String, Integer> p2);
    
    @NotNull
    protected final Collection<Integer> getIndices() {
        final Collection<Integer> values = this.idPerType.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        return values;
    }
    
    private static final int getId$lambda$0(final TypeRegistry this$0, final String it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.idCounter.getAndIncrement();
    }
}
