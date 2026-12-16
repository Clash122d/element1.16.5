// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.sync.Semaphore;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.SendChannel;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.sync.SemaphoreKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ProducerScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ReceiveChannel;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B?\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0014J\u001f\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0094@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0011\u001a\u00020\u0017H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlow;", "flow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "concurrency", "", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "(Lkotlinx/coroutines/flow/Flow;ILkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "additionalToStringProps", "", "collectTo", "", "scope", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "produceImpl", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ChannelFlowMerge<T> extends ChannelFlow<T>
{
    private final Flow<Flow<T>> flow;
    private final int concurrency;
    
    @NotNull
    @Override
    protected ChannelFlow<T> create(@NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        return new ChannelFlowMerge(this.flow, this.concurrency, context, capacity, onBufferOverflow);
    }
    
    @NotNull
    @Override
    public ReceiveChannel<T> produceImpl(@NotNull final CoroutineScope scope) {
        return FlowCoroutineKt.flowProduce(scope, this.context, this.capacity, (Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ?>)this.getCollectToFun$kotlinx_coroutines_core());
    }
    
    @Nullable
    @Override
    protected Object collectTo(@NotNull final ProducerScope<? super T> scope, @NotNull final Continuation<? super Unit> $completion) {
        final Semaphore semaphore = SemaphoreKt.Semaphore$default(this.concurrency, 0, 2, null);
        final SendingCollector collector = new SendingCollector((SendChannel<? super T>)scope);
        final Job job = $completion.getContext().get((CoroutineContext.Key<Job>)Job.Key);
        final Flow $this$collect$iv = this.flow;
        final int $i$f$collect = 0;
        final Object collect = $this$collect$iv.collect(new FlowCollector<Flow<? extends T>>(job, semaphore, scope, collector) {
            @Nullable
            @Override
            public Object emit(final Object value, @NotNull final Continuation $completion) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1;
                //     4: ifeq            36
                //     7: aload_2         /* $completion */
                //     8: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1;
                //    11: astore_3       
                //    12: aload_3        
                //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //    16: ldc             -2147483648
                //    18: iand           
                //    19: ifeq            36
                //    22: aload_3        
                //    23: dup            
                //    24: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //    27: ldc             -2147483648
                //    29: isub           
                //    30: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //    33: goto            46
                //    36: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1;
                //    39: dup            
                //    40: aload_0         /* this */
                //    41: aload_2         /* $completion */
                //    42: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
                //    45: astore_3        /* $continuation */
                //    46: aload_3         /* $continuation */
                //    47: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.result:Ljava/lang/Object;
                //    50: astore          $result
                //    52: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
                //    55: astore          5
                //    57: aload_3         /* $continuation */
                //    58: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //    61: tableswitch {
                //                0: 84
                //                1: 165
                //          default: 237
                //        }
                //    84: aload           $result
                //    86: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                //    89: aload_1         /* value */
                //    90: aload_3         /* $continuation */
                //    91: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
                //    94: astore          6
                //    96: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;
                //    99: astore          inner
                //   101: iconst_0       
                //   102: istore          $i$a$-collect-ChannelFlowMerge$collectTo$2
                //   104: aload_0         /* this */
                //   105: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1.$job$inlined:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
                //   108: dup            
                //   109: ifnull          118
                //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobKt.ensureActive:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;)V
                //   115: goto            119
                //   118: pop            
                //   119: aload_0         /* this */
                //   120: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1.$semaphore$inlined:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Semaphore;
                //   123: aload_3         /* $continuation */
                //   124: aload_3         /* $continuation */
                //   125: aload_0         /* this */
                //   126: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$0:Ljava/lang/Object;
                //   129: aload_3         /* $continuation */
                //   130: aload_1         /* value */
                //   131: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$1:Ljava/lang/Object;
                //   134: aload_3         /* $continuation */
                //   135: aload           continuation
                //   137: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$2:Ljava/lang/Object;
                //   140: aload_3         /* $continuation */
                //   141: aload           inner
                //   143: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$3:Ljava/lang/Object;
                //   146: aload_3         /* $continuation */
                //   147: iconst_1       
                //   148: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //   151: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Semaphore.acquire:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Ljava/lang/Object;
                //   156: dup            
                //   157: aload           5
                //   159: if_acmpne       203
                //   162: aload           5
                //   164: areturn        
                //   165: aload_3         /* $continuation */
                //   166: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$3:Ljava/lang/Object;
                //   169: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;
                //   172: astore          inner
                //   174: aload_3         /* $continuation */
                //   175: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$2:Ljava/lang/Object;
                //   178: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
                //   181: astore          continuation
                //   183: aload_3         /* $continuation */
                //   184: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$1:Ljava/lang/Object;
                //   187: astore_1        /* value */
                //   188: aload_3         /* $continuation */
                //   189: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$0:Ljava/lang/Object;
                //   192: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1;
                //   195: astore_0        /* this */
                //   196: aload           $result
                //   198: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                //   201: aload           $result
                //   203: pop            
                //   204: aload_0         /* this */
                //   205: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1.$scope$inlined:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;
                //   208: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;
                //   211: aconst_null    
                //   212: aconst_null    
                //   213: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$lambda$1;
                //   216: dup            
                //   217: aload           inner
                //   219: aconst_null    
                //   220: aload_0         /* this */
                //   221: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1;)V
                //   224: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
                //   227: iconst_3       
                //   228: aconst_null    
                //   229: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/BuildersKt.launch$default:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineStart;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
                //   232: pop            
                //   233: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
                //   236: areturn        
                //   237: new             Ljava/lang/IllegalStateException;
                //   240: dup            
                //   241: ldc             "call to 'resume' before 'invoke' with coroutine"
                //   243: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
                //   246: athrow         
                //    StackMapTable: 00 08 24 FC 00 09 07 00 21 FD 00 25 07 00 05 07 00 05 FF 00 21 00 09 07 00 02 07 00 05 07 00 55 07 00 21 07 00 05 07 00 05 07 00 55 07 00 57 01 00 01 07 00 5F 00 F8 00 2D FF 00 25 00 08 07 00 02 07 00 05 07 00 55 07 00 21 07 00 05 07 00 05 07 00 55 07 00 57 00 01 07 00 05 F9 00 21
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        }, $completion);
        if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return collect;
        }
        return Unit.INSTANCE;
    }
    
    @NotNull
    @Override
    protected String additionalToStringProps() {
        return "concurrency=" + this.concurrency;
    }
    
    public ChannelFlowMerge(@NotNull final Flow<? extends Flow<? extends T>> flow, final int concurrency, @NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        super(context, capacity, onBufferOverflow);
        this.flow = (Flow<Flow<T>>)flow;
        this.concurrency = concurrency;
    }
}
