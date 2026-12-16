// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugStringsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImplKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\u0014\u0010\f\u001a\u00020\u00062\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u0015" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/SendElement;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;", "pollResult", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "getPollResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "completeResumeSend", "resumeSendClosed", "closed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeSend", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "otherOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public class SendElement<E> extends Send
{
    private final E pollResult;
    @JvmField
    @NotNull
    public final CancellableContinuation<Unit> cont;
    
    @Nullable
    @Override
    public Symbol tryResumeSend(@Nullable final PrepareOp otherOp) {
        final Object tryResume = this.cont.tryResume(Unit.INSTANCE, (otherOp != null) ? otherOp.desc : null);
        if (tryResume != null) {
            final Object token = tryResume;
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                    throw new AssertionError();
                }
            }
            if (otherOp != null) {
                otherOp.finishPrepare();
            }
            return CancellableContinuationImplKt.RESUME_TOKEN;
        }
        return null;
    }
    
    @Override
    public void completeResumeSend() {
        this.cont.completeResume(CancellableContinuationImplKt.RESUME_TOKEN);
    }
    
    @Override
    public void resumeSendClosed(@NotNull final Closed<?> closed) {
        final Continuation continuation = this.cont;
        final Throwable sendException = closed.getSendException();
        final Continuation continuation2 = continuation;
        final Result.Companion companion = Result.Companion;
        continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(sendException)));
    }
    
    @NotNull
    @Override
    public String toString() {
        return DebugStringsKt.getClassSimpleName(this) + '@' + DebugStringsKt.getHexAddress(this) + '(' + this.getPollResult() + ')';
    }
    
    @Override
    public E getPollResult() {
        return this.pollResult;
    }
    
    public SendElement(final E pollResult, @NotNull final CancellableContinuation<? super Unit> cont) {
        this.pollResult = pollResult;
        this.cont = (CancellableContinuation<Unit>)cont;
    }
}
