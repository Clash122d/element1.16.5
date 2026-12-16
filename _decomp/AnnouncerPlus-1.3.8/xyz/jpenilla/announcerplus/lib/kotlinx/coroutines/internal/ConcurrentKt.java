// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.Executor;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0080\b\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u0002H\u00040\fj\b\u0012\u0004\u0012\u0002H\u0004`\r\"\u0004\b\u0000\u0010\u0004H\u0000\u001a*\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f*\u00060\u0010j\u0002`\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0013H\u0080\b¢\u0006\u0002\u0010\u0014\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000*\f\b\u0000\u0010\u0015\"\u00020\u00102\u00020\u0010¨\u0006\u0016" }, d2 = { "REMOVE_FUTURE_ON_CANCEL", "Ljava/lang/reflect/Method;", "identitySet", "", "E", "expectedSize", "", "removeFutureOnCancel", "", "executor", "Ljava/util/concurrent/Executor;", "subscriberList", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SubscribersList;", "withLock", "T", "Ljava/util/concurrent/locks/ReentrantLock;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ReentrantLock;", "action", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Ljava/util/concurrent/locks/ReentrantLock;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "ReentrantLock", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ConcurrentKt
{
    private static final Method REMOVE_FUTURE_ON_CANCEL;
    
    @NotNull
    public static final <E> List<E> subscriberList() {
        return new CopyOnWriteArrayList<E>();
    }
    
    public static final <T> T withLock(@NotNull final ReentrantLock $this$withLock, @NotNull final Function0<? extends T> action) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$withLock */
        //     3: aload_0         /* $this$withLock */
        //     4: checkcast       Ljava/util/concurrent/locks/Lock;
        //     7: astore_3       
        //     8: iconst_0       
        //     9: istore          4
        //    11: iconst_0       
        //    12: istore          5
        //    14: aload_3        
        //    15: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    20: nop            
        //    21: aload_1         /* action */
        //    22: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    27: astore          5
        //    29: iconst_1       
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    33: aload_3        
        //    34: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    39: iconst_1       
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    43: aload           5
        //    45: goto            67
        //    48: astore          5
        //    50: iconst_1       
        //    51: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    54: aload_3        
        //    55: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    60: iconst_1       
        //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    64: aload           5
        //    66: athrow         
        //    67: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/util/concurrent/locks/ReentrantLock;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0<+TT;>;)TT;
        //    StackMapTable: 00 02 FF 00 30 00 05 07 00 4C 07 00 3A 01 07 00 35 01 00 01 07 00 4E FF 00 12 00 06 07 00 4C 07 00 3A 01 07 00 35 01 07 00 04 00 01 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  20     29     48     67     Any
        //  48     50     48     67     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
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
    public static final <E> Set<E> identitySet(final int expectedSize) {
        final int $i$f$identitySet = 0;
        return Collections.newSetFromMap(new IdentityHashMap<E, Boolean>(expectedSize));
    }
    
    public static final boolean removeFutureOnCancel(@NotNull final Executor executor) {
        try {
            Executor executor3 = executor;
            if (!(executor instanceof ScheduledThreadPoolExecutor)) {
                executor3 = null;
            }
            final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor)executor3;
            if (scheduledThreadPoolExecutor == null) {
                return false;
            }
            final ScheduledThreadPoolExecutor executor2 = scheduledThreadPoolExecutor;
            final Method remove_FUTURE_ON_CANCEL = ConcurrentKt.REMOVE_FUTURE_ON_CANCEL;
            if (remove_FUTURE_ON_CANCEL != null) {
                remove_FUTURE_ON_CANCEL.invoke(executor2, true);
                return true;
            }
            return false;
        }
        catch (final Throwable e) {
            return false;
        }
    }
    
    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        }
        catch (final Throwable e) {
            method = null;
        }
        REMOVE_FUTURE_ON_CANCEL = method;
    }
}
