// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.ExperimentalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause2;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineExceptionHandlerKt;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobCancellationException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobSupport;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.AbstractCoroutine;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005B#\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0012\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J\u0016\u0010\u001a\u001a\u00020\u00032\u000e\u0010\u001b\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eJ\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010 \u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J.\u0010!\u001a\u00020\u00032#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00030#H\u0097\u0001J\u0016\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\nH\u0014J\u0015\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0014¢\u0006\u0002\u0010-J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0096\u0001J\u0019\u00100\u001a\u00020\u00032\u0006\u0010'\u001a\u00028\u0000H\u0096A\u00f8\u0001\u0000¢\u0006\u0002\u00101R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\n8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\n8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R$\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BroadcastCoroutine;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AbstractCoroutine;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BroadcastChannel;", "parentContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "_channel", "active", "", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/BroadcastChannel;Z)V", "get_channel", "()Lkotlinx/coroutines/channels/BroadcastChannel;", "channel", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/SendChannel;", "getChannel", "()Lkotlinx/coroutines/channels/SendChannel;", "isActive", "()Z", "isClosedForSend", "isFull", "onSend", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "cancel", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "cancelInternal", "close", "invokeOnClose", "handler", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "offer", "element", "(Ljava/lang/Object;)Z", "onCancelled", "handled", "onCompleted", "value", "(Lkotlin/Unit;)V", "openSubscription", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
class BroadcastCoroutine<E> extends AbstractCoroutine<Unit> implements ProducerScope<E>, BroadcastChannel<E>
{
    @NotNull
    private final BroadcastChannel<E> _channel;
    
    @Override
    public boolean isActive() {
        return super.isActive();
    }
    
    @NotNull
    @Override
    public SendChannel<E> getChannel() {
        return this;
    }
    
    @Override
    public final void cancel(@Nullable final CancellationException cause) {
        CancellationException ex = cause;
        if (cause == null) {
            final JobSupport this_$iv = this;
            final String message$iv = null;
            final Throwable cause$iv = null;
            final int $i$f$defaultCancellationException$kotlinx_coroutines_core = 0;
            ex = new JobCancellationException(JobSupport.access$cancellationExceptionMessage(this_$iv), cause$iv, this_$iv);
        }
        this.cancelInternal(ex);
    }
    
    @Override
    public void cancelInternal(@NotNull final Throwable cause) {
        final CancellationException exception = JobSupport.toCancellationException$default(this, cause, null, 1, null);
        this._channel.cancel(exception);
        this.cancelCoroutine(exception);
    }
    
    @Override
    protected void onCompleted(@NotNull final Unit value) {
        SendChannel.DefaultImpls.close$default(this._channel, null, 1, null);
    }
    
    @Override
    protected void onCancelled(@NotNull final Throwable cause, final boolean handled) {
        final boolean processed = this._channel.close(cause);
        if (!processed && !handled) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), cause);
        }
    }
    
    @Override
    public boolean close(@Nullable final Throwable cause) {
        final boolean result = this._channel.close(cause);
        this.start();
        return result;
    }
    
    @NotNull
    protected final BroadcastChannel<E> get_channel() {
        return this._channel;
    }
    
    public BroadcastCoroutine(@NotNull final CoroutineContext parentContext, @NotNull final BroadcastChannel<E> _channel, final boolean active) {
        super(parentContext, active);
        this._channel = _channel;
    }
    
    @Override
    public boolean isClosedForSend() {
        return this._channel.isClosedForSend();
    }
    
    @Override
    @java.lang.Deprecated
    public boolean isFull() {
        return this._channel.isFull();
    }
    
    @NotNull
    @Override
    public SelectClause2<E, SendChannel<E>> getOnSend() {
        return this._channel.getOnSend();
    }
    
    @ExperimentalCoroutinesApi
    @Override
    public void invokeOnClose(@NotNull final Function1<? super Throwable, Unit> handler) {
        this._channel.invokeOnClose(handler);
    }
    
    @Override
    public boolean offer(final E element) {
        return this._channel.offer(element);
    }
    
    @NotNull
    @Override
    public ReceiveChannel<E> openSubscription() {
        return this._channel.openSubscription();
    }
    
    @Nullable
    @Override
    public Object send(final E element, @NotNull final Continuation<? super Unit> continuation) {
        return send$suspendImpl(this, element, continuation);
    }
    
    static /* synthetic */ Object send$suspendImpl(final BroadcastCoroutine this, final Object element, final Continuation continuation) {
        return this._channel.send((E)element, continuation);
    }
}
