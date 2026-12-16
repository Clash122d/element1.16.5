// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.flow;

import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002Be\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012:\u0010\u0007\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0097@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0013RD\u0010\u0007\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014" }, d2 = { "Lkotlinx/coroutines/flow/DistinctFlowImpl;", "T", "Lkotlinx/coroutines/flow/Flow;", "upstream", "keySelector", "Lkotlin/Function1;", "", "areEquivalent", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "old", "new", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
final class DistinctFlowImpl<T> implements Flow<T>
{
    private final Flow<T> upstream;
    @JvmField
    @NotNull
    public final Function1<T, Object> keySelector;
    @JvmField
    @NotNull
    public final Function2<Object, Object, Boolean> areEquivalent;
    
    @InternalCoroutinesApi
    @Nullable
    @Override
    public Object collect(@NotNull final FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/jvm/internal/Ref$ObjectRef.<init>:()V
        //     7: astore_3       
        //     8: aload_3        
        //     9: getstatic       kotlinx/coroutines/flow/internal/NullSurrogateKt.NULL:Lkotlinx/coroutines/internal/Symbol;
        //    12: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //    15: aload_0         /* this */
        //    16: getfield        kotlinx/coroutines/flow/DistinctFlowImpl.upstream:Lkotlinx/coroutines/flow/Flow;
        //    19: astore          $this$collect$iv
        //    21: iconst_0       
        //    22: istore          $i$f$collect
        //    24: aload           $this$collect$iv
        //    26: new             Lkotlinx/coroutines/flow/DistinctFlowImpl$collect$$inlined$collect$1;
        //    29: dup            
        //    30: aload_0         /* this */
        //    31: aload_3         /* previousKey */
        //    32: aload_1         /* collector */
        //    33: invokespecial   kotlinx/coroutines/flow/DistinctFlowImpl$collect$$inlined$collect$1.<init>:(Lkotlinx/coroutines/flow/DistinctFlowImpl;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlinx/coroutines/flow/FlowCollector;)V
        //    36: checkcast       Lkotlinx/coroutines/flow/FlowCollector;
        //    39: aload_2         /* $completion */
        //    40: invokeinterface kotlinx/coroutines/flow/Flow.collect:(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
        //    45: dup            
        //    46: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    49: if_acmpne       53
        //    52: areturn        
        //    53: pop            
        //    54: nop            
        //    55: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    58: areturn        
        //    Signature:
        //  (Lkotlinx/coroutines/flow/FlowCollector<-TT;>;Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object;
        //    StackMapTable: 00 01 FF 00 35 00 06 07 00 02 07 00 49 07 00 53 07 00 32 07 00 07 01 00 01 07 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public DistinctFlowImpl(@NotNull final Flow<? extends T> upstream, @NotNull final Function1<? super T, ?> keySelector, @NotNull final Function2<Object, Object, Boolean> areEquivalent) {
        this.upstream = (Flow<T>)upstream;
        this.keySelector = (Function1<T, Object>)keySelector;
        this.areEquivalent = areEquivalent;
    }
}
