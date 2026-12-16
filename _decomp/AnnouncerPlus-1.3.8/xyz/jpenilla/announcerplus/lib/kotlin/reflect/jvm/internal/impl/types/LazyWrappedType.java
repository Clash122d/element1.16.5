// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class LazyWrappedType extends WrappedType
{
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final Function0<KotlinType> computation;
    @NotNull
    private final NotNullLazyValue<KotlinType> lazyValue;
    
    public LazyWrappedType(@NotNull final StorageManager storageManager, @NotNull final Function0<? extends KotlinType> computation) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(computation, "computation");
        this.storageManager = storageManager;
        this.computation = (Function0<KotlinType>)computation;
        this.lazyValue = this.storageManager.createLazyValue((Function0<? extends KotlinType>)this.computation);
    }
    
    @NotNull
    @Override
    protected KotlinType getDelegate() {
        return this.lazyValue.invoke();
    }
    
    @Override
    public boolean isComputed() {
        return this.lazyValue.isComputed();
    }
    
    @NotNull
    @Override
    public LazyWrappedType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return new LazyWrappedType(this.storageManager, new LazyWrappedType$$Lambda$0(kotlinTypeRefiner, this));
    }
    
    private static final KotlinType refine$lambda$0(final KotlinTypeRefiner $kotlinTypeRefiner, final LazyWrappedType this$0) {
        Intrinsics.checkNotNullParameter($kotlinTypeRefiner, "$kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return $kotlinTypeRefiner.refineType(this$0.computation.invoke());
    }
}
