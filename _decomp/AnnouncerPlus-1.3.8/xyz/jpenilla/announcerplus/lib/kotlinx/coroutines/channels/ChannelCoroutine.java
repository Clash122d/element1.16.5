// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlin.internal.LowPriorityInOverloadResolution;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.ObsoleteCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.ReplaceWith;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.ExperimentalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause1;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobCancellationException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobSupport;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.AbstractCoroutine;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0004B#\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\"\u001a\u00020\u0003H\u0016J\u0012\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010$H\u0007J\u0016\u0010\"\u001a\u00020\u00032\u000e\u0010#\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0016J\u0013\u0010(\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010$H\u0096\u0001J.\u0010)\u001a\u00020\u00032#\u0010*\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010$¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00030+H\u0097\u0001J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0096\u0003J\u0016\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u00102J\u0010\u00103\u001a\u0004\u0018\u00018\u0000H\u0096\u0001¢\u0006\u0002\u00104J\u0011\u00105\u001a\u00028\u0000H\u0096A\u00f8\u0001\u0000¢\u0006\u0002\u00106J\u001f\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0097A\u00f8\u0001\u0000\u00f8\u0001\u0000\u00f8\u0001\u0001¢\u0006\u0004\b8\u00106J\u0013\u00109\u001a\u0004\u0018\u00018\u0000H\u0097A\u00f8\u0001\u0000¢\u0006\u0002\u00106J\u0019\u0010:\u001a\u00020\u00032\u0006\u00101\u001a\u00028\u0000H\u0096A\u00f8\u0001\u0000¢\u0006\u0002\u0010;R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u00158\u0016X\u0097\u0005\u00f8\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0017R$\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f0\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006<" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ChannelCoroutine;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AbstractCoroutine;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Channel;", "parentContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "_channel", "active", "", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/Channel;Z)V", "get_channel", "()Lkotlinx/coroutines/channels/Channel;", "channel", "getChannel", "isClosedForReceive", "()Z", "isClosedForSend", "isEmpty", "isFull", "onReceive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveOrClosed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ValueOrClosed;", "getOnReceiveOrClosed", "onReceiveOrNull", "getOnReceiveOrNull", "onSend", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/SendChannel;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "cancel", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "cancelInternal", "close", "invokeOnClose", "handler", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "iterator", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ChannelIterator;", "offer", "element", "(Ljava/lang/Object;)Z", "poll", "()Ljava/lang/Object;", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveOrClosed", "receiveOrClosed-ZYPwvRU", "receiveOrNull", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public class ChannelCoroutine<E> extends AbstractCoroutine<Unit> implements Channel<E>
{
    @NotNull
    private final Channel<E> _channel;
    
    @NotNull
    public final Channel<E> getChannel() {
        return this;
    }
    
    @Override
    public final void cancel(@Nullable final CancellationException cause) {
        if (this.isClosedForReceive()) {
            return;
        }
        CancellationException ex;
        if ((ex = cause) == null) {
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
    
    @NotNull
    protected final Channel<E> get_channel() {
        return this._channel;
    }
    
    public ChannelCoroutine(@NotNull final CoroutineContext parentContext, @NotNull final Channel<E> _channel, final boolean active) {
        super(parentContext, active);
        this._channel = _channel;
    }
    
    @Override
    public boolean isClosedForReceive() {
        return this._channel.isClosedForReceive();
    }
    
    @Override
    public boolean isClosedForSend() {
        return this._channel.isClosedForSend();
    }
    
    @Override
    public boolean isEmpty() {
        return this._channel.isEmpty();
    }
    
    @Override
    @java.lang.Deprecated
    public boolean isFull() {
        return this._channel.isFull();
    }
    
    @NotNull
    @Override
    public SelectClause1<E> getOnReceive() {
        return this._channel.getOnReceive();
    }
    
    @NotNull
    @Override
    public SelectClause1<ValueOrClosed<E>> getOnReceiveOrClosed() {
        return this._channel.getOnReceiveOrClosed();
    }
    
    @NotNull
    @Override
    @java.lang.Deprecated
    public SelectClause1<E> getOnReceiveOrNull() {
        return this._channel.getOnReceiveOrNull();
    }
    
    @NotNull
    @Override
    public SelectClause2<E, SendChannel<E>> getOnSend() {
        return this._channel.getOnSend();
    }
    
    @Override
    public boolean close(@Nullable final Throwable cause) {
        return this._channel.close(cause);
    }
    
    @ExperimentalCoroutinesApi
    @Override
    public void invokeOnClose(@NotNull final Function1<? super Throwable, Unit> handler) {
        this._channel.invokeOnClose(handler);
    }
    
    @NotNull
    @Override
    public ChannelIterator<E> iterator() {
        return this._channel.iterator();
    }
    
    @Override
    public boolean offer(final E element) {
        return this._channel.offer(element);
    }
    
    @Nullable
    @Override
    public E poll() {
        return this._channel.poll();
    }
    
    @Nullable
    @Override
    public Object receive(@NotNull final Continuation<? super E> continuation) {
        return receive$suspendImpl(this, continuation);
    }
    
    static /* synthetic */ Object receive$suspendImpl(final ChannelCoroutine this, final Continuation continuation) {
        return this._channel.receive(continuation);
    }
    
    @InternalCoroutinesApi
    @Nullable
    @Override
    public Object receiveOrClosed-ZYPwvRU(@NotNull final Continuation<? super ValueOrClosed<? extends E>> continuation) {
        return receiveOrClosed-ZYPwvRU$suspendImpl(this, continuation);
    }
    
    static /* synthetic */ Object receiveOrClosed-ZYPwvRU$suspendImpl(final ChannelCoroutine this, final Continuation continuation) {
        return this._channel.receiveOrClosed-ZYPwvRU(continuation);
    }
    
    @Deprecated(message = "Deprecated in favor of receiveOrClosed and receiveOrNull extension", level = DeprecationLevel.WARNING, replaceWith = @ReplaceWith(imports = { "xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.receiveOrNull" }, expression = "receiveOrNull"))
    @ObsoleteCoroutinesApi
    @LowPriorityInOverloadResolution
    @Nullable
    @Override
    @java.lang.Deprecated
    public Object receiveOrNull(@NotNull final Continuation<? super E> continuation) {
        return receiveOrNull$suspendImpl(this, continuation);
    }
    
    @java.lang.Deprecated
    static /* synthetic */ Object receiveOrNull$suspendImpl(final ChannelCoroutine this, final Continuation continuation) {
        return this._channel.receiveOrNull(continuation);
    }
    
    @Nullable
    @Override
    public Object send(final E element, @NotNull final Continuation<? super Unit> continuation) {
        return send$suspendImpl(this, element, continuation);
    }
    
    static /* synthetic */ Object send$suspendImpl(final ChannelCoroutine this, final Object element, final Continuation continuation) {
        return this._channel.send((E)element, continuation);
    }
}
