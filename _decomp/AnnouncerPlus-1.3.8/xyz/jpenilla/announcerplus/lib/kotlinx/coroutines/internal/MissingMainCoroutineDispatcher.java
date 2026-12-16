// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DisposableHandle;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinNothingValueException;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Delay;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0016J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\fH\u0002J\u001e\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016J\b\u0010 \u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/MissingMainCoroutineDispatcher;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/MainCoroutineDispatcher;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Delay;", "cause", "", "errorHint", "", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "immediate", "getImmediate", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "delay", "", "time", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "invokeOnTimeout", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "timeMillis", "isDispatchNeeded", "", "missing", "scheduleResumeAfterDelay", "continuation", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "toString", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class MissingMainCoroutineDispatcher extends MainCoroutineDispatcher implements Delay
{
    private final Throwable cause;
    private final String errorHint;
    
    @NotNull
    @Override
    public MainCoroutineDispatcher getImmediate() {
        return this;
    }
    
    @Override
    public boolean isDispatchNeeded(@NotNull final CoroutineContext context) {
        this.missing();
        throw new KotlinNothingValueException();
    }
    
    @Nullable
    @Override
    public Object delay(final long time, @NotNull final Continuation<?> $completion) {
        this.missing();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public DisposableHandle invokeOnTimeout(final long timeMillis, @NotNull final Runnable block, @NotNull final CoroutineContext context) {
        this.missing();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    public Void dispatch(@NotNull final CoroutineContext context, @NotNull final Runnable block) {
        this.missing();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    public Void scheduleResumeAfterDelay(final long timeMillis, @NotNull final CancellableContinuation<? super Unit> continuation) {
        this.missing();
        throw new KotlinNothingValueException();
    }
    
    private final Void missing() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/MissingMainCoroutineDispatcher.cause:Ljava/lang/Throwable;
        //     4: ifnonnull       18
        //     7: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/MainDispatchersKt.throwMissingMainDispatcherException:()Ljava/lang/Void;
        //    10: new             Lxyz/jpenilla/announcerplus/lib/kotlin/KotlinNothingValueException;
        //    13: dup            
        //    14: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/KotlinNothingValueException.<init>:()V
        //    17: athrow         
        //    18: new             Ljava/lang/StringBuilder;
        //    21: dup            
        //    22: invokespecial   java/lang/StringBuilder.<init>:()V
        //    25: ldc             "Module with the Main dispatcher had failed to initialize"
        //    27: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    30: aload_0         /* this */
        //    31: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/MissingMainCoroutineDispatcher.errorHint:Ljava/lang/String;
        //    34: dup            
        //    35: ifnull          85
        //    38: astore_2       
        //    39: iconst_0       
        //    40: istore_3       
        //    41: iconst_0       
        //    42: istore          4
        //    44: aload_2        
        //    45: astore          5
        //    47: astore          7
        //    49: iconst_0       
        //    50: istore          $i$a$-let-MissingMainCoroutineDispatcher$missing$message$1
        //    52: new             Ljava/lang/StringBuilder;
        //    55: dup            
        //    56: invokespecial   java/lang/StringBuilder.<init>:()V
        //    59: ldc             ". "
        //    61: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    64: aload           it
        //    66: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    69: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    72: astore          8
        //    74: aload           7
        //    76: aload           8
        //    78: dup            
        //    79: ifnull          85
        //    82: goto            88
        //    85: pop            
        //    86: ldc             ""
        //    88: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    91: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    94: astore_1        /* message */
        //    95: new             Ljava/lang/IllegalStateException;
        //    98: dup            
        //    99: aload_1         /* message */
        //   100: aload_0         /* this */
        //   101: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/MissingMainCoroutineDispatcher.cause:Ljava/lang/Throwable;
        //   104: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   107: checkcast       Ljava/lang/Throwable;
        //   110: athrow         
        //    StackMapTable: 00 03 12 FF 00 42 00 01 07 00 02 00 02 07 00 57 07 00 67 FF 00 02 00 01 07 00 02 00 02 07 00 57 07 00 67
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Dispatchers.Main[missing" + ((this.cause != null) ? (", cause=" + this.cause) : "") + ']';
    }
    
    public MissingMainCoroutineDispatcher(@Nullable final Throwable cause, @Nullable final String errorHint) {
        this.cause = cause;
        this.errorHint = errorHint;
    }
}
