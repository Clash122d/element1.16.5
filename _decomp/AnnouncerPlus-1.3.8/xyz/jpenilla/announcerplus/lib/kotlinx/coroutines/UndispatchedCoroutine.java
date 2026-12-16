// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ScopeCoroutine;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/UndispatchedCoroutine;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "uCont", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "afterResume", "", "state", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class UndispatchedCoroutine<T> extends ScopeCoroutine<T>
{
    @Override
    protected void afterResume(@Nullable final Object state) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/UndispatchedCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //     5: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionStateKt.recoverResult:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Ljava/lang/Object;
        //     8: astore_2        /* result */
        //     9: aload_0         /* this */
        //    10: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/UndispatchedCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    18: astore_3       
        //    19: aconst_null    
        //    20: astore          countOrElement$iv
        //    22: iconst_0       
        //    23: istore          $i$f$withCoroutineContext
        //    25: aload_3         /* context$iv */
        //    26: aload           countOrElement$iv
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    31: astore          oldValue$iv
        //    33: nop            
        //    34: iconst_0       
        //    35: istore          $i$a$-withCoroutineContext-UndispatchedCoroutine$afterResume$1
        //    37: aload_0         /* this */
        //    38: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/UndispatchedCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    41: aload_2         /* result */
        //    42: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //    47: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //    50: astore          8
        //    52: aload_3         /* context$iv */
        //    53: aload           oldValue$iv
        //    55: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    58: goto            72
        //    61: astore          8
        //    63: aload_3         /* context$iv */
        //    64: aload           oldValue$iv
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    69: aload           8
        //    71: athrow         
        //    72: return         
        //    StackMapTable: 00 02 FF 00 3D 00 07 07 00 02 07 00 42 07 00 42 07 00 44 05 01 07 00 42 00 01 07 00 46 FD 00 0A 01 07 00 38
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  33     52     61     72     Any
        //  61     63     61     72     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public UndispatchedCoroutine(@NotNull final CoroutineContext context, @NotNull final Continuation<? super T> uCont) {
        super(context, uCont);
    }
}
