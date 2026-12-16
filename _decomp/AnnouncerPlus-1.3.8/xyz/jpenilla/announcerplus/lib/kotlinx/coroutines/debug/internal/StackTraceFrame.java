// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/StackTraceFrame;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "stackTraceElement", "Ljava/lang/StackTraceElement;", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Ljava/lang/StackTraceElement;)V", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "getStackTraceElement", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class StackTraceFrame implements CoroutineStackFrame
{
    @Nullable
    private final CoroutineStackFrame callerFrame;
    private final StackTraceElement stackTraceElement;
    
    @NotNull
    @Override
    public StackTraceElement getStackTraceElement() {
        return this.stackTraceElement;
    }
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        return this.callerFrame;
    }
    
    public StackTraceFrame(@Nullable final CoroutineStackFrame callerFrame, @NotNull final StackTraceElement stackTraceElement) {
        this.callerFrame = callerFrame;
        this.stackTraceElement = stackTraceElement;
    }
}
