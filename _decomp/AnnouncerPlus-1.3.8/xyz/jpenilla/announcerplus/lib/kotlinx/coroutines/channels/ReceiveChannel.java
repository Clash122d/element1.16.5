// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.ExperimentalCoroutinesApi;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.LowPriorityInOverloadResolution;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.ObsoleteCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.ReplaceWith;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause1;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0017J\u0014\u0010\u0015\u001a\u00020\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H'J\u001a\u0010\u0015\u001a\u00020\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001aH&J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH¦\u0002J\u000f\u0010\u001d\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u001eJ\u0011\u0010\u001f\u001a\u00028\u0000H¦@\u00f8\u0001\u0000¢\u0006\u0002\u0010 J\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH§@\u00f8\u0001\u0000\u00f8\u0001\u0000\u00f8\u0001\u0001¢\u0006\u0004\b\"\u0010 J\u0013\u0010#\u001a\u0004\u0018\u00018\u0000H§@\u00f8\u0001\u0000¢\u0006\u0002\u0010 R\u001a\u0010\u0003\u001a\u00020\u00048&X§\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00048&X§\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0006\u001a\u0004\b\b\u0010\u0007R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR)\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000b8&X§\u0004\u00f8\u0001\u0000¢\u0006\f\u0012\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\rR\"\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b8&X§\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\r\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006$" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "E", "", "isClosedForReceive", "", "isClosedForReceive$annotations", "()V", "()Z", "isEmpty", "isEmpty$annotations", "onReceive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveOrClosed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ValueOrClosed;", "getOnReceiveOrClosed$annotations", "getOnReceiveOrClosed", "onReceiveOrNull", "getOnReceiveOrNull$annotations", "getOnReceiveOrNull", "cancel", "", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "iterator", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ChannelIterator;", "poll", "()Ljava/lang/Object;", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveOrClosed", "receiveOrClosed-ZYPwvRU", "receiveOrNull", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public interface ReceiveChannel<E>
{
    boolean isClosedForReceive();
    
    boolean isEmpty();
    
    @Nullable
    Object receive(@NotNull final Continuation<? super E> p0);
    
    @NotNull
    SelectClause1<E> getOnReceive();
    
    @Deprecated(message = "Deprecated in favor of receiveOrClosed and receiveOrNull extension", level = DeprecationLevel.WARNING, replaceWith = @ReplaceWith(imports = { "xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.receiveOrNull" }, expression = "receiveOrNull"))
    @ObsoleteCoroutinesApi
    @LowPriorityInOverloadResolution
    @Nullable
    @java.lang.Deprecated
    Object receiveOrNull(@NotNull final Continuation<? super E> p0);
    
    @NotNull
    @java.lang.Deprecated
    SelectClause1<E> getOnReceiveOrNull();
    
    @InternalCoroutinesApi
    @Nullable
    Object receiveOrClosed-ZYPwvRU(@NotNull final Continuation<? super ValueOrClosed<? extends E>> p0);
    
    @NotNull
    SelectClause1<ValueOrClosed<E>> getOnReceiveOrClosed();
    
    @Nullable
    E poll();
    
    @NotNull
    ChannelIterator<E> iterator();
    
    void cancel(@Nullable final CancellationException p0);
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
    }
}
