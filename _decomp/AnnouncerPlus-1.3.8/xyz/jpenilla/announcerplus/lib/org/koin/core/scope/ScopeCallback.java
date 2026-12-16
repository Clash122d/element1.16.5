// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.scope;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/ScopeCallback;", "", "onScopeClose", "", "scope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "koin-core" })
public interface ScopeCallback
{
    void onScopeClose(@NotNull final Scope p0);
}
