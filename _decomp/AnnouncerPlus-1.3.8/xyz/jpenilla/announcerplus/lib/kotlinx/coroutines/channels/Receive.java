// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J#\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0011H&R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveOrClosed;", "()V", "offerResult", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "getOfferResult", "()Lkotlinx/coroutines/internal/Symbol;", "resumeOnCancellationFun", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "", "value", "(Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "resumeReceiveClosed", "closed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class Receive<E> extends LockFreeLinkedListNode implements ReceiveOrClosed<E>
{
    @NotNull
    @Override
    public Symbol getOfferResult() {
        return AbstractChannelKt.OFFER_SUCCESS;
    }
    
    public abstract void resumeReceiveClosed(@NotNull final Closed<?> p0);
    
    @Nullable
    public Function1<Throwable, Unit> resumeOnCancellationFun(final E value) {
        return null;
    }
}
