// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.NullSurrogateKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.FusibleFlow;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.AbstractSharedFlow;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u0010052\b\u0012\u0004\u0012\u00028\u0000062\b\u0012\u0004\u0012\u00028\u0000072\b\u0012\u0004\u0012\u00028\u000008B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0096@\u00f8\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010\u000fR\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000*8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R*\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b3\u0010$\u001a\u0004\b0\u00101\"\u0004\b2\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl;", "T", "", "initialState", "<init>", "(Ljava/lang/Object;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expect", "update", "", "compareAndSet", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowSlot;", "createSlot", "()Lkotlinx/coroutines/flow/StateFlowSlot;", "", "size", "", "createSlotArray", "(I)[Lkotlinx/coroutines/flow/StateFlowSlot;", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "context", "capacity", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "fuse", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)Lkotlinx/coroutines/flow/Flow;", "resetReplayCache", "()V", "tryEmit", "(Ljava/lang/Object;)Z", "expectedState", "newState", "updateState", "", "getReplayCache", "()Ljava/util/List;", "replayCache", "sequence", "I", "getValue", "()Ljava/lang/Object;", "setValue", "getValue$annotations", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/CancellableFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/FusibleFlow;" })
final class StateFlowImpl<T> extends AbstractSharedFlow<StateFlowSlot> implements MutableStateFlow<T>, CancellableFlow<T>, FusibleFlow<T>
{
    private volatile Object _state;
    private int sequence;
    
    @Override
    public T getValue() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: astore_1       
        //     4: aload_0         /* this */
        //     5: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl._state:Ljava/lang/Object;
        //     8: astore_2        /* value$iv */
        //     9: iconst_0       
        //    10: istore_3        /* $i$f$unbox */
        //    11: aload_2         /* value$iv */
        //    12: aload_1         /* this_$iv */
        //    13: if_acmpne       20
        //    16: aconst_null    
        //    17: goto            21
        //    20: aload_2         /* value$iv */
        //    21: areturn        
        //    Signature:
        //  ()TT;
        //    StackMapTable: 00 02 FE 00 14 07 00 5A 07 00 5C 01 40 07 00 5C
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void setValue(final T value) {
        final Object expectedState = null;
        Object null = value;
        if (value == null) {
            null = NullSurrogateKt.NULL;
        }
        this.updateState(expectedState, null);
    }
    
    @Override
    public boolean compareAndSet(final T expect, final T update) {
        Object null = expect;
        if (expect == null) {
            null = NullSurrogateKt.NULL;
        }
        Object null2 = update;
        if (update == null) {
            null2 = NullSurrogateKt.NULL;
        }
        return this.updateState(null, null2);
    }
    
    private final boolean updateState(final Object expectedState, final Object newState) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_3        /* curSequence */
        //     2: aload_0         /* this */
        //     3: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.getSlots:()[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //     6: checkcast       [Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowSlot;
        //     9: astore          curSlots
        //    11: aload_0         /* this */
        //    12: astore          lock$iv
        //    14: iconst_0       
        //    15: istore          $i$f$synchronized
        //    17: iconst_0       
        //    18: istore          7
        //    20: iconst_0       
        //    21: istore          8
        //    23: aload           lock$iv
        //    25: monitorenter   
        //    26: nop            
        //    27: iconst_0       
        //    28: istore          $i$a$-synchronized-StateFlowImpl$updateState$1
        //    30: aload_0         /* this */
        //    31: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl._state:Ljava/lang/Object;
        //    34: astore          oldState
        //    36: aload_1         /* expectedState */
        //    37: ifnull          60
        //    40: aload           oldState
        //    42: aload_1         /* expectedState */
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    46: iconst_1       
        //    47: ixor           
        //    48: ifeq            60
        //    51: iconst_0       
        //    52: istore          14
        //    54: aload           5
        //    56: monitorexit    
        //    57: iload           14
        //    59: ireturn        
        //    60: aload           oldState
        //    62: aload_2         /* newState */
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    66: ifeq            78
        //    69: iconst_1       
        //    70: istore          13
        //    72: aload           5
        //    74: monitorexit    
        //    75: iload           13
        //    77: ireturn        
        //    78: aload_0         /* this */
        //    79: aload_2         /* newState */
        //    80: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl._state:Ljava/lang/Object;
        //    83: aload_0         /* this */
        //    84: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.sequence:I
        //    87: istore_3        /* curSequence */
        //    88: iload_3         /* curSequence */
        //    89: iconst_1       
        //    90: iand           
        //    91: ifne            109
        //    94: iload_3         /* curSequence */
        //    95: dup            
        //    96: istore          11
        //    98: iconst_1       
        //    99: iadd           
        //   100: istore_3        /* curSequence */
        //   101: aload_0         /* this */
        //   102: iload_3         /* curSequence */
        //   103: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.sequence:I
        //   106: goto            125
        //   109: aload_0         /* this */
        //   110: iload_3         /* curSequence */
        //   111: iconst_2       
        //   112: iadd           
        //   113: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.sequence:I
        //   116: iconst_1       
        //   117: istore          12
        //   119: aload           5
        //   121: monitorexit    
        //   122: iload           12
        //   124: ireturn        
        //   125: aload_0         /* this */
        //   126: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.getSlots:()[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //   129: checkcast       [Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowSlot;
        //   132: astore          curSlots
        //   134: nop            
        //   135: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   138: astore          8
        //   140: aload           lock$iv
        //   142: monitorexit    
        //   143: goto            154
        //   146: astore          8
        //   148: aload           lock$iv
        //   150: monitorexit    
        //   151: aload           8
        //   153: athrow         
        //   154: nop            
        //   155: nop            
        //   156: aload           curSlots
        //   158: dup            
        //   159: ifnull          222
        //   162: astore          $this$forEach$iv
        //   164: iconst_0       
        //   165: istore          $i$f$forEach
        //   167: aload           $this$forEach$iv
        //   169: astore          7
        //   171: aload           7
        //   173: arraylength    
        //   174: istore          8
        //   176: iconst_0       
        //   177: istore          9
        //   179: iload           9
        //   181: iload           8
        //   183: if_icmpge       219
        //   186: aload           7
        //   188: iload           9
        //   190: aaload         
        //   191: astore          element$iv
        //   193: aload           element$iv
        //   195: astore          it
        //   197: iconst_0       
        //   198: istore          $i$a$-forEach-StateFlowImpl$updateState$2
        //   200: aload           it
        //   202: dup            
        //   203: ifnull          212
        //   206: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowSlot.makePending:()V
        //   209: goto            213
        //   212: pop            
        //   213: iinc            9, 1
        //   216: goto            179
        //   219: goto            223
        //   222: pop            
        //   223: aload_0         /* this */
        //   224: astore          lock$iv
        //   226: iconst_0       
        //   227: istore          $i$f$synchronized
        //   229: iconst_0       
        //   230: istore          7
        //   232: iconst_0       
        //   233: istore          8
        //   235: aload           lock$iv
        //   237: monitorenter   
        //   238: nop            
        //   239: iconst_0       
        //   240: istore          $i$a$-synchronized-StateFlowImpl$updateState$3
        //   242: aload_0         /* this */
        //   243: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.sequence:I
        //   246: iload_3         /* curSequence */
        //   247: if_icmpne       266
        //   250: aload_0         /* this */
        //   251: iload_3         /* curSequence */
        //   252: iconst_1       
        //   253: iadd           
        //   254: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.sequence:I
        //   257: iconst_1       
        //   258: istore          10
        //   260: aload           5
        //   262: monitorexit    
        //   263: iload           10
        //   265: ireturn        
        //   266: aload_0         /* this */
        //   267: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.sequence:I
        //   270: istore_3        /* curSequence */
        //   271: aload_0         /* this */
        //   272: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl.getSlots:()[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
        //   275: checkcast       [Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowSlot;
        //   278: astore          curSlots
        //   280: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   283: astore          8
        //   285: aload           lock$iv
        //   287: monitorexit    
        //   288: goto            299
        //   291: astore          8
        //   293: aload           lock$iv
        //   295: monitorexit    
        //   296: aload           8
        //   298: athrow         
        //   299: nop            
        //   300: goto            155
        //    StackMapTable: 00 10 FF 00 3C 00 0B 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 02 01 01 01 01 07 00 5C 00 00 11 1E FC 00 0F 01 FF 00 14 00 08 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 02 01 01 00 01 07 00 79 FF 00 07 00 0C 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 02 01 01 07 00 73 01 07 00 5C 01 00 00 FA 00 00 FF 00 17 00 0B 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 6A 01 07 00 6A 01 01 07 00 5C 00 00 FF 00 20 00 0D 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 6A 01 07 00 6A 01 01 07 00 7B 07 00 7B 01 00 01 07 00 7B 00 FF 00 05 00 0B 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 6A 01 07 00 6A 01 01 07 00 5C 00 00 FF 00 02 00 0B 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 02 01 01 07 00 73 01 07 00 5C 00 01 07 00 6A FF 00 00 00 0B 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 5C 01 00 00 01 07 00 5C 00 00 FF 00 2A 00 0B 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 02 01 01 01 01 07 00 5C 00 00 FF 00 18 00 0A 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 02 01 01 00 01 00 01 07 00 79 FF 00 07 00 0B 07 00 02 07 00 5C 07 00 5C 01 07 00 6A 07 00 02 01 01 07 00 73 01 07 00 5C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  26     54     146    154    Any
        //  60     72     146    154    Any
        //  78     119    146    154    Any
        //  125    140    146    154    Any
        //  146    148    146    154    Any
        //  238    260    291    299    Any
        //  266    285    291    299    Any
        //  291    293    291    299    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<T> getReplayCache() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.getValue());
    }
    
    @Override
    public boolean tryEmit(final T value) {
        this.setValue(value);
        return true;
    }
    
    @Nullable
    @Override
    public Object emit(final T value, @NotNull final Continuation<? super Unit> $completion) {
        this.setValue(value);
        return Unit.INSTANCE;
    }
    
    @Override
    public void resetReplayCache() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }
    
    @Nullable
    @Override
    public Object collect(@NotNull FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0050: {
            if ($completion instanceof StateFlowImpl$collect.StateFlowImpl$collect$1) {
                final StateFlowImpl$collect.StateFlowImpl$collect$1 stateFlowImpl$collect$1 = (StateFlowImpl$collect.StateFlowImpl$collect$1)$completion;
                if ((stateFlowImpl$collect$1.label & Integer.MIN_VALUE) != 0x0) {
                    final StateFlowImpl$collect.StateFlowImpl$collect$1 stateFlowImpl$collect$2 = stateFlowImpl$collect$1;
                    stateFlowImpl$collect$2.label -= Integer.MIN_VALUE;
                    break Label_0050;
                }
            }
            $continuation = (Continuation)new StateFlowImpl$collect.StateFlowImpl$collect$1(this, (Continuation)$completion);
        }
        final Object $result = ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
    Label_0159_Outer:
        while (true) {
        Label_0345_Outer:
            while (true) {
                while (true) {
                    switch (((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).label) {
                        case 0: {
                            ResultKt.throwOnFailure($result);
                            StateFlowSlot slot = this.allocateSlot();
                            try {
                                while (true) {
                                Label_0535_Outer:
                                    while (true) {
                                        if (collector instanceof SubscribedFlowCollector) {
                                            final SubscribedFlowCollector subscribedFlowCollector = (SubscribedFlowCollector)collector;
                                            final Continuation $completion2 = $continuation;
                                            ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$0 = this;
                                            ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$1 = collector;
                                            ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$2 = slot;
                                            ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).label = 1;
                                            if (subscribedFlowCollector.onSubscription($completion2) == coroutine_SUSPENDED) {
                                                return coroutine_SUSPENDED;
                                            }
                                        }
                                        final int $i$f$currentCoroutineContext = 0;
                                        Job collectorJob = $continuation.getContext().get((CoroutineContext.Key<Job>)Job.Key);
                                        Object oldState = null;
                                        while (true) {
                                            while (true) {
                                                final Object newState = this._state;
                                                final Job $this$ensureActive = collectorJob;
                                                if ($this$ensureActive != null) {
                                                    JobKt.ensureActive($this$ensureActive);
                                                }
                                                if (oldState == null || (Intrinsics.areEqual(oldState, newState) ^ true)) {
                                                    final SubscribedFlowCollector subscribedFlowCollector2 = (SubscribedFlowCollector)collector;
                                                    final Symbol this_$iv = NullSurrogateKt.NULL;
                                                    final int $i$f$unbox = 0;
                                                    final Object o = (newState == this_$iv) ? null : newState;
                                                    final Continuation continuation = $continuation;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$0 = this;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$1 = collector;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$2 = slot;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$3 = collectorJob;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$4 = oldState;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$5 = newState;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).label = 2;
                                                    if (subscribedFlowCollector2.emit(o, continuation) == coroutine_SUSPENDED) {
                                                        return coroutine_SUSPENDED;
                                                    }
                                                    oldState = newState;
                                                }
                                                if (!slot.takePending()) {
                                                    final StateFlowSlot stateFlowSlot = slot;
                                                    final Continuation $completion3 = $continuation;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$0 = this;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$1 = collector;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$2 = slot;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$3 = collectorJob;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$4 = oldState;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$5 = newState;
                                                    ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).label = 3;
                                                    if (stateFlowSlot.awaitPending($completion3) == coroutine_SUSPENDED) {
                                                        return coroutine_SUSPENDED;
                                                    }
                                                }
                                            }
                                            final Object newState = ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$5;
                                            oldState = ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$4;
                                            collectorJob = (Job)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$3;
                                            slot = (StateFlowSlot)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$2;
                                            collector = (FlowCollector)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$1;
                                            this = (StateFlowImpl)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$0;
                                            ResultKt.throwOnFailure($result);
                                            continue Label_0159_Outer;
                                        }
                                        slot = (StateFlowSlot)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$2;
                                        collector = (FlowCollector)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$1;
                                        this = (StateFlowImpl)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$0;
                                        ResultKt.throwOnFailure($result);
                                        continue Label_0535_Outer;
                                    }
                                    final Object newState = ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$5;
                                    Object oldState = ((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$4;
                                    Job collectorJob = (Job)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$3;
                                    slot = (StateFlowSlot)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$2;
                                    collector = (FlowCollector)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$1;
                                    this = (StateFlowImpl)((StateFlowImpl$collect.StateFlowImpl$collect$1)$continuation).L$0;
                                    ResultKt.throwOnFailure($result);
                                    continue Label_0159_Outer;
                                }
                            }
                            finally {
                                this.freeSlot(slot);
                            }
                            break;
                        }
                        case 1: {
                            continue Label_0345_Outer;
                        }
                        case 2: {
                            continue;
                        }
                        case 3: {
                            continue Label_0159_Outer;
                        }
                    }
                    break;
                }
                break;
            }
            break;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    @NotNull
    @Override
    protected StateFlowSlot createSlot() {
        return new StateFlowSlot();
    }
    
    @NotNull
    @Override
    protected StateFlowSlot[] createSlotArray(final int size) {
        return new StateFlowSlot[size];
    }
    
    @NotNull
    @Override
    public Flow<T> fuse(@NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        return StateFlowKt.fuseStateFlow((StateFlow<? extends T>)this, context, capacity, onBufferOverflow);
    }
    
    public StateFlowImpl(@NotNull final Object initialState) {
        this._state = initialState;
    }
}
