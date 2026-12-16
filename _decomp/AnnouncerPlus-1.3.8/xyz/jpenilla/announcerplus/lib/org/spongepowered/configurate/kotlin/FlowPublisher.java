// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive.TransactionFailedException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.CheckedFunction;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive.Disposable;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive.Subscriber;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import java.util.concurrent.Executor;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive.Publisher;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J2\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0002\"\u0004\b\u0001\u0010\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0018H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/FlowPublisher;", "V", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/reactive/Publisher;", "flow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "scope", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;)V", "executor", "Ljava/util/concurrent/Executor;", "getFlow", "()Lkotlinx/coroutines/flow/Flow;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "hasSubscribers", "", "map", "R", "mapper", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/util/CheckedFunction;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/reactive/TransactionFailedException;", "subscribe", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/reactive/Disposable;", "subscriber", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/reactive/Subscriber;", "extra-kotlin" })
public final class FlowPublisher<V> implements Publisher<V>
{
    private final Executor executor;
    @NotNull
    private final Flow<V> flow;
    @NotNull
    private final CoroutineScope scope;
    
    @NotNull
    @Override
    public Executor executor() {
        return this.executor;
    }
    
    @NotNull
    @Override
    public Disposable subscribe(@NotNull final Subscriber<? super V> subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final Job ret = FlowKt.launchIn(FlowKt.onCompletion(FlowKt.catch(FlowKt.onEach((Flow<?>)this.flow, (Function2<?, ? super Continuation<? super Unit>, ?>)new FlowPublisher$subscribe$ret.FlowPublisher$subscribe$ret$1((Subscriber)subscriber, (Continuation)null)), (Function3<? super FlowCollector<?>, ? super Throwable, ? super Continuation<? super Unit>, ?>)new FlowPublisher$subscribe$ret.FlowPublisher$subscribe$ret$2((Subscriber)subscriber, (Continuation)null)), (Function3<? super FlowCollector<?>, ? super Throwable, ? super Continuation<? super Unit>, ?>)new FlowPublisher$subscribe$ret.FlowPublisher$subscribe$ret$3((Subscriber)subscriber, (Continuation)null)), this.scope);
        return (Disposable)new FlowPublisher$subscribe.FlowPublisher$subscribe$1(ret);
    }
    
    @Override
    public boolean hasSubscribers() {
        return JobKt.isActive(this.scope.getCoroutineContext());
    }
    
    @NotNull
    @Override
    public <R> Publisher<R> map(@NotNull final CheckedFunction<? super V, ? extends R, TransactionFailedException> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        final Flow $this$map$iv = this.flow;
        final int $i$f$map = 0;
        final Flow $this$unsafeTransform$iv$iv = $this$map$iv;
        final int $i$f$unsafeTransform = 0;
        final int $i$f$unsafeFlow = 0;
        return new FlowPublisher<R>((Flow<? extends R>)new Flow<R>($this$unsafeTransform$iv$iv, mapper) {
            @Nullable
            @Override
            public Object collect(@NotNull final FlowCollector collector, @NotNull final Continuation $completion) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: aload_1         /* collector */
                //     2: aload_2         /* $completion */
                //     3: astore_3       
                //     4: astore          $receiver
                //     6: iconst_0       
                //     7: istore          $i$a$-unsafeFlow-FlowKt__EmittersKt$unsafeTransform$1
                //     9: aload_0         /* this */
                //    10: getfield        xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/FlowPublisher$map$$inlined$map$1.$this_unsafeTransform$inlined:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;
                //    13: astore          6
                //    15: aload_2         /* $completion */
                //    16: astore          7
                //    18: iconst_0       
                //    19: istore          $i$f$collect
                //    21: aload           $this$collect$iv
                //    23: new             Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/FlowPublisher$map$$inlined$map$1$2;
                //    26: dup            
                //    27: aload           $receiver
                //    29: aload_0         /* this */
                //    30: invokespecial   xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/FlowPublisher$map$$inlined$map$1$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/kotlin/FlowPublisher$map$$inlined$map$1;)V
                //    33: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;
                //    36: aload           7
                //    38: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow.collect:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Ljava/lang/Object;
                //    43: dup            
                //    44: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
                //    47: if_acmpne       51
                //    50: areturn        
                //    51: pop            
                //    52: nop            
                //    53: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
                //    56: areturn        
                //    StackMapTable: 00 01 FF 00 33 00 09 07 00 02 07 00 3A 07 00 44 07 00 44 07 00 3A 01 07 00 07 07 00 44 01 00 01 07 00 05
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        }, this.scope);
    }
    
    @NotNull
    public final Flow<V> getFlow() {
        return this.flow;
    }
    
    @NotNull
    public final CoroutineScope getScope() {
        return this.scope;
    }
    
    public FlowPublisher(@NotNull final Flow<? extends V> flow, @NotNull final CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.flow = (Flow<V>)flow;
        this.scope = scope;
        this.executor = (Executor)new FlowPublisher$executor.FlowPublisher$executor$1(this);
    }
}
