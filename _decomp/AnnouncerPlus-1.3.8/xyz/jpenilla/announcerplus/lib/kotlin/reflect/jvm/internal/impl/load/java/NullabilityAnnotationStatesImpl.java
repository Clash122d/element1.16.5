// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;

public final class NullabilityAnnotationStatesImpl<T> implements NullabilityAnnotationStates<T>
{
    @NotNull
    private final Map<FqName, T> states;
    @NotNull
    private final LockBasedStorageManager storageManager;
    @NotNull
    private final MemoizedFunctionToNullable<FqName, T> cache;
    
    public NullabilityAnnotationStatesImpl(@NotNull final Map<FqName, ? extends T> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.states = (Map<FqName, T>)states;
        this.storageManager = new LockBasedStorageManager("Java nullability annotation states");
        final MemoizedFunctionToNullable<FqName, T> memoizedFunctionWithNullableValues = this.storageManager.createMemoizedFunctionWithNullableValues((Function1<? super FqName, ? extends T>)new NullabilityAnnotationStatesImpl$$Lambda$0(this));
        Intrinsics.checkNotNullExpressionValue(memoizedFunctionWithNullableValues, "createMemoizedFunctionWithNullableValues(...)");
        this.cache = memoizedFunctionWithNullableValues;
    }
    
    @Nullable
    @Override
    public T get(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.cache.invoke(fqName);
    }
    
    private static final Object cache$lambda$0(final NullabilityAnnotationStatesImpl this$0, final FqName it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(it);
        return FqNamesUtilKt.findValueForMostSpecificFqname(it, (Map<FqName, ?>)this$0.states);
    }
}
