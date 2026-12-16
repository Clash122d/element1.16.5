// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugStringsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImplKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\u0014\u0010\u0016\u001a\u00020\u00122\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J!\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00028\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e¨\u0006 " }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveOrClosed;", "closeCause", "", "(Ljava/lang/Throwable;)V", "offerResult", "getOfferResult", "()Lkotlinx/coroutines/channels/Closed;", "pollResult", "getPollResult", "receiveException", "getReceiveException", "()Ljava/lang/Throwable;", "sendException", "getSendException", "completeResumeReceive", "", "value", "(Ljava/lang/Object;)V", "completeResumeSend", "resumeSendClosed", "closed", "toString", "", "tryResumeReceive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "otherOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Lkotlinx/coroutines/internal/Symbol;", "tryResumeSend", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class Closed<E> extends Send implements ReceiveOrClosed<E>
{
    @JvmField
    @Nullable
    public final Throwable closeCause;
    
    @NotNull
    public final Throwable getSendException() {
        Throwable closeCause;
        if ((closeCause = this.closeCause) == null) {
            closeCause = new ClosedSendChannelException("Channel was closed");
        }
        return closeCause;
    }
    
    @NotNull
    public final Throwable getReceiveException() {
        Throwable closeCause;
        if ((closeCause = this.closeCause) == null) {
            closeCause = new ClosedReceiveChannelException("Channel was closed");
        }
        return closeCause;
    }
    
    @NotNull
    @Override
    public Closed<E> getOfferResult() {
        return this;
    }
    
    @NotNull
    @Override
    public Closed<E> getPollResult() {
        return this;
    }
    
    @Nullable
    @Override
    public Symbol tryResumeSend(@Nullable final PrepareOp otherOp) {
        final Symbol it = CancellableContinuationImplKt.RESUME_TOKEN;
        final int n = 0;
        if (otherOp != null) {
            otherOp.finishPrepare();
        }
        return it;
    }
    
    @Override
    public void completeResumeSend() {
    }
    
    @Nullable
    @Override
    public Symbol tryResumeReceive(final E value, @Nullable final PrepareOp otherOp) {
        final Symbol it = CancellableContinuationImplKt.RESUME_TOKEN;
        final int n = 0;
        if (otherOp != null) {
            otherOp.finishPrepare();
        }
        return it;
    }
    
    @Override
    public void completeResumeReceive(final E value) {
    }
    
    @Override
    public void resumeSendClosed(@NotNull final Closed<?> closed) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!false) {
                throw new AssertionError();
            }
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Closed@" + DebugStringsKt.getHexAddress(this) + '[' + this.closeCause + ']';
    }
    
    public Closed(@Nullable final Throwable closeCause) {
        this.closeCause = closeCause;
    }
}
