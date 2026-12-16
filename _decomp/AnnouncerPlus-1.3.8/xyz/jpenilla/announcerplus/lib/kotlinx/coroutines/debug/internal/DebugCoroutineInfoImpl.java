// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.SequenceScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import java.lang.ref.WeakReference;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\b\u0010$\u001a\u00020\u000eH\u0016J!\u0010%\u001a\u00020&2\u0006\u0010 \u001a\u00020\u000e2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(H\u0000¢\u0006\u0002\b)J%\u0010*\u001a\u00020&*\b\u0012\u0004\u0012\u00020\u00150+2\b\u0010'\u001a\u0004\u0018\u00010\fH\u0082P\u00f8\u0001\u0000¢\u0006\u0002\u0010,R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006-" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "creationStackBottom", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/StackTraceFrame;", "sequenceNumber", "", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/debug/internal/StackTraceFrame;J)V", "_context", "Ljava/lang/ref/WeakReference;", "_lastObservedFrame", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "_state", "", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getCreationStackBottom", "()Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "creationStackTrace", "", "Ljava/lang/StackTraceElement;", "getCreationStackTrace", "()Ljava/util/List;", "value", "lastObservedFrame", "getLastObservedFrame$kotlinx_coroutines_core", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "setLastObservedFrame$kotlinx_coroutines_core", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)V", "lastObservedThread", "Ljava/lang/Thread;", "state", "getState", "()Ljava/lang/String;", "lastObservedStackTrace", "toString", "updateState", "", "frame", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "updateState$kotlinx_coroutines_core", "yieldFrames", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/SequenceScope;", "(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class DebugCoroutineInfoImpl
{
    private final WeakReference<CoroutineContext> _context;
    private String _state;
    @JvmField
    @Nullable
    public Thread lastObservedThread;
    private WeakReference<CoroutineStackFrame> _lastObservedFrame;
    @Nullable
    private final StackTraceFrame creationStackBottom;
    @JvmField
    public final long sequenceNumber;
    
    @Nullable
    public final CoroutineContext getContext() {
        return this._context.get();
    }
    
    @NotNull
    public final List<StackTraceElement> getCreationStackTrace() {
        return this.creationStackTrace();
    }
    
    @NotNull
    public final String getState() {
        return this._state;
    }
    
    @Nullable
    public final CoroutineStackFrame getLastObservedFrame$kotlinx_coroutines_core() {
        final WeakReference<CoroutineStackFrame> lastObservedFrame = this._lastObservedFrame;
        return (lastObservedFrame != null) ? ((CoroutineStackFrame)lastObservedFrame.get()) : null;
    }
    
    public final void setLastObservedFrame$kotlinx_coroutines_core(@Nullable final CoroutineStackFrame value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* value */
        //     2: dup            
        //     3: ifnull          38
        //     6: astore_2       
        //     7: iconst_0       
        //     8: istore_3       
        //     9: iconst_0       
        //    10: istore          4
        //    12: aload_2        
        //    13: astore          5
        //    15: astore          7
        //    17: iconst_0       
        //    18: istore          $i$a$-let-DebugCoroutineInfoImpl$lastObservedFrame$1
        //    20: new             Ljava/lang/ref/WeakReference;
        //    23: dup            
        //    24: aload           it
        //    26: invokespecial   java/lang/ref/WeakReference.<init>:(Ljava/lang/Object;)V
        //    29: astore          8
        //    31: aload           7
        //    33: aload           8
        //    35: goto            40
        //    38: pop            
        //    39: aconst_null    
        //    40: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl._lastObservedFrame:Ljava/lang/ref/WeakReference;
        //    43: return         
        //    StackMapTable: 00 02 FF 00 26 00 02 07 00 02 07 00 5B 00 02 07 00 02 07 00 5B FF 00 01 00 02 07 00 02 07 00 5B 00 02 07 00 02 07 00 49
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final List<StackTraceElement> lastObservedStackTrace() {
        final CoroutineStackFrame lastObservedFrame$kotlinx_coroutines_core = this.getLastObservedFrame$kotlinx_coroutines_core();
        if (lastObservedFrame$kotlinx_coroutines_core != null) {
            CoroutineStackFrame frame = lastObservedFrame$kotlinx_coroutines_core;
            final ArrayList result = new ArrayList();
            while (frame != null) {
                final StackTraceElement stackTraceElement = frame.getStackTraceElement();
                if (stackTraceElement != null) {
                    final StackTraceElement it = stackTraceElement;
                    final int n = 0;
                    result.add(it);
                }
                frame = frame.getCallerFrame();
            }
            return result;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    private final List<StackTraceElement> creationStackTrace() {
        final StackTraceFrame creationStackBottom = this.creationStackBottom;
        if (creationStackBottom != null) {
            final StackTraceFrame bottom = creationStackBottom;
            return SequencesKt___SequencesKt.toList(SequencesKt__SequenceBuilderKt.sequence((Function2<? super SequenceScope<? super StackTraceElement>, ? super Continuation<? super Unit>, ?>)new DebugCoroutineInfoImpl$creationStackTrace.DebugCoroutineInfoImpl$creationStackTrace$1(this, bottom, (Continuation)null)));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    public final void updateState$kotlinx_coroutines_core(@NotNull final String state, @NotNull final Continuation<?> frame) {
        if (Intrinsics.areEqual(this._state, state) && Intrinsics.areEqual(state, "SUSPENDED") && this.getLastObservedFrame$kotlinx_coroutines_core() != null) {
            return;
        }
        this._state = state;
        Continuation<?> continuation = frame;
        if (!(frame instanceof CoroutineStackFrame)) {
            continuation = null;
        }
        this.setLastObservedFrame$kotlinx_coroutines_core((CoroutineStackFrame)continuation);
        this.lastObservedThread = (Intrinsics.areEqual(state, "RUNNING") ? Thread.currentThread() : null);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "DebugCoroutineInfo(state=" + this.getState() + ",context=" + this.getContext() + ')';
    }
    
    @Nullable
    public final StackTraceFrame getCreationStackBottom() {
        return this.creationStackBottom;
    }
    
    public DebugCoroutineInfoImpl(@Nullable final CoroutineContext context, @Nullable final StackTraceFrame creationStackBottom, final long sequenceNumber) {
        this.creationStackBottom = creationStackBottom;
        this.sequenceNumber = sequenceNumber;
        this._context = new WeakReference<CoroutineContext>(context);
        this._state = "CREATED";
    }
}
