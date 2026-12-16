// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.OnUndeliveredElementKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicDesc;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.UndeliveredElementException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImplKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012 \u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0018\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0014J\u0015\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00028\u00002\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 H\u0014¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\rH\u0014J\n\u0010$\u001a\u0004\u0018\u00010\u0017H\u0014J\u0016\u0010%\u001a\u0004\u0018\u00010\u00172\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 H\u0014J\u0014\u0010&\u001a\u0004\u0018\u00010'2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017H\u0002R\u0014\u0010\b\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\r8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\r8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\r8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0012\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006(" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ConflatedChannel;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel;", "onUndeliveredElement", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OnUndeliveredElement;", "(Lkotlin/jvm/functions/Function1;)V", "bufferDebugString", "", "getBufferDebugString", "()Ljava/lang/String;", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "isEmpty", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ReentrantLock;", "value", "", "enqueueReceiveInternal", "receive", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;", "offerInternal", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "onCancelIdempotent", "wasClosed", "pollInternal", "pollSelectInternal", "updateValueLocked", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/UndeliveredElementException;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public class ConflatedChannel<E> extends AbstractChannel<E>
{
    private final ReentrantLock lock;
    private Object value;
    
    @Override
    protected final boolean isBufferAlwaysEmpty() {
        return false;
    }
    
    @Override
    protected final boolean isBufferEmpty() {
        return this.value == AbstractChannelKt.EMPTY;
    }
    
    @Override
    protected final boolean isBufferAlwaysFull() {
        return false;
    }
    
    @Override
    protected final boolean isBufferFull() {
        return false;
    }
    
    @Override
    public boolean isEmpty() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ConflatedChannel.lock:Ljava/util/concurrent/locks/ReentrantLock;
        //     4: astore_1        /* $this$withLock$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$withLock */
        //     7: aload_1         /* $this$withLock$iv */
        //     8: checkcast       Ljava/util/concurrent/locks/Lock;
        //    11: astore_3       
        //    12: iconst_0       
        //    13: istore          4
        //    15: iconst_0       
        //    16: istore          5
        //    18: aload_3        
        //    19: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    24: nop            
        //    25: iconst_0       
        //    26: istore          $i$a$-withLock-ConflatedChannel$isEmpty$1
        //    28: aload_0         /* this */
        //    29: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ConflatedChannel.isEmptyImpl:()Z
        //    32: istore          5
        //    34: aload_3        
        //    35: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    40: iload           5
        //    42: goto            56
        //    45: astore          5
        //    47: aload_3        
        //    48: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    53: aload           5
        //    55: athrow         
        //    56: nop            
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 2D 00 05 07 00 02 07 00 50 01 07 00 45 01 00 01 07 00 52 FF 00 0A 00 07 07 00 02 07 00 50 01 07 00 45 01 01 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  24     34     45     56     Any
        //  45     47     45     56     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected Object offerInternal(final E element) {
        Object receive = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        Label_0262: {
            try {
                final int n = 0;
                final Closed<?> closedForSend = this.getClosedForSend();
                if (closedForSend != null) {
                    final Closed it = closedForSend;
                    final int n2 = 0;
                    return it;
                }
                if (this.value == AbstractChannelKt.EMPTY) {
                    while (true) {
                        final ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed = this.takeFirstReceiveOrPeekClosed();
                        if (takeFirstReceiveOrPeekClosed == null) {
                            break;
                        }
                        receive = takeFirstReceiveOrPeekClosed;
                        if (receive instanceof Closed) {
                            final Object object = receive;
                            Intrinsics.checkNotNull(object);
                            return object;
                        }
                        final Object object2 = receive;
                        Intrinsics.checkNotNull(object2);
                        final Symbol token = ((ReceiveOrClosed<E>)object2).tryResumeReceive(element, null);
                        if (token != null) {
                            if (DebugKt.getASSERTIONS_ENABLED()) {
                                final int n3 = 0;
                                if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                                    throw new AssertionError();
                                }
                            }
                            final Unit instance = Unit.INSTANCE;
                            break Label_0262;
                        }
                    }
                }
                final UndeliveredElementException updateValueLocked = this.updateValueLocked(element);
                if (updateValueLocked != null) {
                    final UndeliveredElementException it2 = updateValueLocked;
                    final int n4 = 0;
                    throw it2;
                }
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            finally {
                lock.unlock();
            }
        }
        final Object object3 = receive;
        Intrinsics.checkNotNull(object3);
        ((ReceiveOrClosed<E>)object3).completeResumeReceive(element);
        final Object object4 = receive;
        Intrinsics.checkNotNull(object4);
        return ((ReceiveOrClosed)object4).getOfferResult();
    }
    
    @NotNull
    @Override
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        Object receive = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        Label_0318: {
            try {
                final int n = 0;
                final Closed<?> closedForSend = this.getClosedForSend();
                if (closedForSend != null) {
                    final Closed it = closedForSend;
                    final int n2 = 0;
                    return it;
                }
                if (this.value == AbstractChannelKt.EMPTY) {
                    while (true) {
                        final TryOfferDesc offerOp = (TryOfferDesc)this.describeTryOffer(element);
                        final Object failure = select.performAtomicTrySelect(offerOp);
                        if (failure == null) {
                            receive = ((LockFreeLinkedListNode.RemoveFirstDesc)offerOp).getResult();
                            final Unit instance = Unit.INSTANCE;
                            break Label_0318;
                        }
                        if (failure == AbstractChannelKt.OFFER_FAILED) {
                            break;
                        }
                        if (failure == AtomicKt.RETRY_ATOMIC) {
                            continue;
                        }
                        if (failure == SelectKt.getALREADY_SELECTED() || failure instanceof Closed) {
                            return failure;
                        }
                        throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + failure).toString());
                    }
                }
                if (!select.trySelect()) {
                    return SelectKt.getALREADY_SELECTED();
                }
                final UndeliveredElementException updateValueLocked = this.updateValueLocked(element);
                if (updateValueLocked != null) {
                    final UndeliveredElementException it2 = updateValueLocked;
                    final int n3 = 0;
                    throw it2;
                }
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            finally {
                lock.unlock();
            }
        }
        final Object object = receive;
        Intrinsics.checkNotNull(object);
        ((ReceiveOrClosed<E>)object).completeResumeReceive(element);
        final Object object2 = receive;
        Intrinsics.checkNotNull(object2);
        return ((ReceiveOrClosed)object2).getOfferResult();
    }
    
    @Nullable
    @Override
    protected Object pollInternal() {
        Object result = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            if (this.value == AbstractChannelKt.EMPTY) {
                Object o;
                if ((o = this.getClosedForSend()) == null) {
                    o = AbstractChannelKt.POLL_FAILED;
                }
                return o;
            }
            result = this.value;
            this.value = AbstractChannelKt.EMPTY;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        return result;
    }
    
    @Nullable
    @Override
    protected Object pollSelectInternal(@NotNull final SelectInstance<?> select) {
        Object result = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            if (this.value == AbstractChannelKt.EMPTY) {
                Object o;
                if ((o = this.getClosedForSend()) == null) {
                    o = AbstractChannelKt.POLL_FAILED;
                }
                return o;
            }
            if (!select.trySelect()) {
                return SelectKt.getALREADY_SELECTED();
            }
            result = this.value;
            this.value = AbstractChannelKt.EMPTY;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        return result;
    }
    
    @Override
    protected void onCancelIdempotent(final boolean wasClosed) {
        Object undeliveredElementException = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            undeliveredElementException = this.updateValueLocked(AbstractChannelKt.EMPTY);
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        super.onCancelIdempotent(wasClosed);
        final Object o = undeliveredElementException;
        if (o != null) {
            final UndeliveredElementException it = (UndeliveredElementException)o;
            final int n2 = 0;
            throw it;
        }
    }
    
    private final UndeliveredElementException updateValueLocked(final Object element) {
        final Object old = this.value;
        UndeliveredElementException ex;
        if (old == AbstractChannelKt.EMPTY) {
            ex = null;
        }
        else {
            final Function1<E, Unit> onUndeliveredElement = this.onUndeliveredElement;
            ex = ((onUndeliveredElement != null) ? OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(onUndeliveredElement, old, null, 2, null) : null);
        }
        final UndeliveredElementException undeliveredElementException = ex;
        this.value = element;
        return undeliveredElementException;
    }
    
    @Override
    protected boolean enqueueReceiveInternal(@NotNull final Receive<? super E> receive) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ConflatedChannel.lock:Ljava/util/concurrent/locks/ReentrantLock;
        //     4: astore_2        /* $this$withLock$iv */
        //     5: iconst_0       
        //     6: istore_3        /* $i$f$withLock */
        //     7: aload_2         /* $this$withLock$iv */
        //     8: checkcast       Ljava/util/concurrent/locks/Lock;
        //    11: astore          4
        //    13: iconst_0       
        //    14: istore          5
        //    16: iconst_0       
        //    17: istore          6
        //    19: aload           4
        //    21: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    26: nop            
        //    27: iconst_0       
        //    28: istore          $i$a$-withLock-ConflatedChannel$enqueueReceiveInternal$1
        //    30: aload_0         /* this */
        //    31: aload_1         /* receive */
        //    32: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel.enqueueReceiveInternal:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;)Z
        //    35: istore          6
        //    37: aload           4
        //    39: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    44: iload           6
        //    46: goto            61
        //    49: astore          6
        //    51: aload           4
        //    53: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    58: aload           6
        //    60: athrow         
        //    61: nop            
        //    62: ireturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive<-TE;>;)Z
        //    StackMapTable: 00 02 FF 00 31 00 06 07 00 02 07 00 FD 07 00 50 01 07 00 45 01 00 01 07 00 52 FF 00 0B 00 08 07 00 02 07 00 FD 07 00 50 01 07 00 45 01 01 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  26     37     49     61     Any
        //  49     51     49     61     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected String getBufferDebugString() {
        return "(value=" + this.value + ')';
    }
    
    public ConflatedChannel(@Nullable final Function1<? super E, Unit> onUndeliveredElement) {
        super(onUndeliveredElement);
        this.lock = new ReentrantLock();
        this.value = AbstractChannelKt.EMPTY;
    }
}
