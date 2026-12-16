// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;

public final class LazyScopeAdapter extends AbstractScopeAdapter
{
    @NotNull
    private final NotNullLazyValue<MemberScope> lazyScope;
    
    @JvmOverloads
    public LazyScopeAdapter(@NotNull final StorageManager storageManager, @NotNull final Function0<? extends MemberScope> getScope) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(getScope, "getScope");
        this.lazyScope = storageManager.createLazyValue((Function0<? extends MemberScope>)new LazyScopeAdapter$$Lambda$0(getScope));
    }
    
    @NotNull
    @Override
    protected MemberScope getWorkerScope() {
        return this.lazyScope.invoke();
    }
    
    @JvmOverloads
    public LazyScopeAdapter(@NotNull final Function0<? extends MemberScope> getScope) {
        Intrinsics.checkNotNullParameter(getScope, "getScope");
        this(null, getScope, 1, null);
    }
    
    private static final MemberScope lazyScope$lambda$1(final Function0 $getScope) {
        Intrinsics.checkNotNullParameter($getScope, "$getScope");
        final MemberScope it = $getScope.invoke();
        final int n = 0;
        return (it instanceof AbstractScopeAdapter) ? ((AbstractScopeAdapter)it).getActualScope() : it;
    }
}
