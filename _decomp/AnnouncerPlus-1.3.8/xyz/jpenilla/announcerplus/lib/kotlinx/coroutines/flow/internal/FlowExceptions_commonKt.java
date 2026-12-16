// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0081\b\u001a\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0000¨\u0006\b" }, d2 = { "checkIndexOverflow", "", "index", "checkOwnership", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbortFlowException;", "owner", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class FlowExceptions_commonKt
{
    public static final void checkOwnership(@NotNull final AbortFlowException $this$checkOwnership, @NotNull final FlowCollector<?> owner) {
        if ($this$checkOwnership.getOwner() != owner) {
            throw $this$checkOwnership;
        }
    }
    
    @PublishedApi
    public static final int checkIndexOverflow(final int index) {
        final int $i$f$checkIndexOverflow = 0;
        if (index < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        return index;
    }
}
