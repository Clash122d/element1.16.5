// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugStringsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScopeKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ProduceKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ReceiveChannel;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BroadcastKt;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BroadcastChannel;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineStart;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ProducerScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001f\u0010\u001d\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010 J\u001f\u0010!\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\fH¤@\u00f8\u0001\u0000¢\u0006\u0002\u0010\"J&\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH$J\u0010\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010%H\u0016J&\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010)\u001a\u00020\u0016H\u0016R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R9\u0010\n\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b8@X\u0080\u0004\u00f8\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlow;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/FusibleFlow;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "collectToFun", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "", "getCollectToFun$kotlinx_coroutines_core", "()Lkotlin/jvm/functions/Function2;", "produceCapacity", "getProduceCapacity", "()I", "additionalToStringProps", "", "broadcastImpl", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BroadcastChannel;", "scope", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "start", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineStart;", "collect", "collector", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectTo", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "dropChannelOperators", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "fuse", "produceImpl", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "toString", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
@InternalCoroutinesApi
public abstract class ChannelFlow<T> implements FusibleFlow<T>
{
    @JvmField
    @NotNull
    public final CoroutineContext context;
    @JvmField
    public final int capacity;
    @JvmField
    @NotNull
    public final BufferOverflow onBufferOverflow;
    
    @NotNull
    public final Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> getCollectToFun$kotlinx_coroutines_core() {
        return (Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object>)new ChannelFlow$collectToFun.ChannelFlow$collectToFun$1(this, (Continuation)null);
    }
    
    private final int getProduceCapacity() {
        return (this.capacity == -3) ? -2 : this.capacity;
    }
    
    @Nullable
    public Flow<T> dropChannelOperators() {
        return null;
    }
    
    @NotNull
    @Override
    public Flow<T> fuse(@NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (capacity == -1) {
                throw new AssertionError();
            }
        }
        final CoroutineContext newContext = context.plus(this.context);
        int newCapacity = 0;
        BufferOverflow newOverflow = null;
        if (onBufferOverflow != BufferOverflow.SUSPEND) {
            newCapacity = capacity;
            newOverflow = onBufferOverflow;
        }
        else {
            int n2;
            if (this.capacity == -3) {
                n2 = capacity;
            }
            else if (capacity == -3) {
                n2 = this.capacity;
            }
            else if (this.capacity == -2) {
                n2 = capacity;
            }
            else if (capacity == -2) {
                n2 = this.capacity;
            }
            else {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n3 = 0;
                    if (this.capacity < 0) {
                        throw new AssertionError();
                    }
                }
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n4 = 0;
                    if (capacity < 0) {
                        throw new AssertionError();
                    }
                }
                final int sum = this.capacity + capacity;
                n2 = ((sum >= 0) ? sum : Integer.MAX_VALUE);
            }
            newCapacity = n2;
            newOverflow = this.onBufferOverflow;
        }
        if (Intrinsics.areEqual(newContext, this.context) && newCapacity == this.capacity && newOverflow == this.onBufferOverflow) {
            return this;
        }
        return this.create(newContext, newCapacity, newOverflow);
    }
    
    @NotNull
    protected abstract ChannelFlow<T> create(@NotNull final CoroutineContext p0, final int p1, @NotNull final BufferOverflow p2);
    
    @Nullable
    protected abstract Object collectTo(@NotNull final ProducerScope<? super T> p0, @NotNull final Continuation<? super Unit> p1);
    
    @NotNull
    public BroadcastChannel<T> broadcastImpl(@NotNull final CoroutineScope scope, @NotNull final CoroutineStart start) {
        final int broadcastCapacity = switch (ChannelFlow$WhenMappings.$EnumSwitchMapping$0[this.onBufferOverflow.ordinal()]) {
            case 1 -> this.getProduceCapacity();
            case 2 -> -1;
            case 3 -> throw new IllegalArgumentException("Broadcast channel does not support BufferOverflow.DROP_LATEST");
            default -> throw new NoWhenBranchMatchedException();
        };
        return BroadcastKt.broadcast$default(scope, this.context, broadcastCapacity, start, null, this.getCollectToFun$kotlinx_coroutines_core(), 8, null);
    }
    
    @NotNull
    public ReceiveChannel<T> produceImpl(@NotNull final CoroutineScope scope) {
        return ProduceKt.produce$default(scope, this.context, this.getProduceCapacity(), this.onBufferOverflow, CoroutineStart.ATOMIC, null, this.getCollectToFun$kotlinx_coroutines_core(), 16, null);
    }
    
    @Nullable
    @Override
    public Object collect(@NotNull final FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        return collect$suspendImpl(this, collector, $completion);
    }
    
    static /* synthetic */ Object collect$suspendImpl(final ChannelFlow this, final FlowCollector collector, final Continuation $completion) {
        final Object coroutineScope = CoroutineScopeKt.coroutineScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new ChannelFlow$collect.ChannelFlow$collect$2(this, collector, (Continuation)null), (Continuation<? super Object>)$completion);
        if (coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return coroutineScope;
        }
        return Unit.INSTANCE;
    }
    
    @Nullable
    protected String additionalToStringProps() {
        return null;
    }
    
    @NotNull
    @Override
    public String toString() {
        final ArrayList props = new ArrayList(4);
        final String additionalToStringProps = this.additionalToStringProps();
        if (additionalToStringProps != null) {
            final String it = additionalToStringProps;
            final int n = 0;
            props.add(it);
        }
        if (this.context != EmptyCoroutineContext.INSTANCE) {
            props.add("context=" + this.context);
        }
        if (this.capacity != -3) {
            props.add("capacity=" + this.capacity);
        }
        if (this.onBufferOverflow != BufferOverflow.SUSPEND) {
            props.add("onBufferOverflow=" + this.onBufferOverflow);
        }
        return DebugStringsKt.getClassSimpleName(this) + '[' + CollectionsKt___CollectionsKt.joinToString$default(props, ", ", null, null, 0, null, null, 62, null) + ']';
    }
    
    public ChannelFlow(@NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        this.context = context;
        this.capacity = capacity;
        this.onBufferOverflow = onBufferOverflow;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.capacity == -1) {
                throw new AssertionError();
            }
        }
    }
}
