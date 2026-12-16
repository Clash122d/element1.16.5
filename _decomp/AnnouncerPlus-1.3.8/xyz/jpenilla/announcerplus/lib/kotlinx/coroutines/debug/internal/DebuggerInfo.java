// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineName;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.ContinuationInterceptor;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineId;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.io.Serializable;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u0011\u0010\u001b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000f¨\u0006 " }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebuggerInfo;", "Ljava/io/Serializable;", "source", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "(Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;Lkotlin/coroutines/CoroutineContext;)V", "coroutineId", "", "getCoroutineId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "dispatcher", "", "getDispatcher", "()Ljava/lang/String;", "lastObservedStackTrace", "", "Ljava/lang/StackTraceElement;", "getLastObservedStackTrace", "()Ljava/util/List;", "lastObservedThreadName", "getLastObservedThreadName", "lastObservedThreadState", "getLastObservedThreadState", "name", "getName", "sequenceNumber", "getSequenceNumber", "()J", "state", "getState", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
@PublishedApi
public final class DebuggerInfo implements Serializable
{
    @Nullable
    private final Long coroutineId;
    @Nullable
    private final String dispatcher;
    @Nullable
    private final String name;
    @NotNull
    private final String state;
    @Nullable
    private final String lastObservedThreadState;
    @Nullable
    private final String lastObservedThreadName;
    @NotNull
    private final List<StackTraceElement> lastObservedStackTrace;
    private final long sequenceNumber;
    
    @Nullable
    public final Long getCoroutineId() {
        return this.coroutineId;
    }
    
    @Nullable
    public final String getDispatcher() {
        return this.dispatcher;
    }
    
    @Nullable
    public final String getName() {
        return this.name;
    }
    
    @NotNull
    public final String getState() {
        return this.state;
    }
    
    @Nullable
    public final String getLastObservedThreadState() {
        return this.lastObservedThreadState;
    }
    
    @Nullable
    public final String getLastObservedThreadName() {
        return this.lastObservedThreadName;
    }
    
    @NotNull
    public final List<StackTraceElement> getLastObservedStackTrace() {
        return this.lastObservedStackTrace;
    }
    
    public final long getSequenceNumber() {
        return this.sequenceNumber;
    }
    
    public DebuggerInfo(@NotNull final DebugCoroutineInfoImpl source, @NotNull final CoroutineContext context) {
        final CoroutineId coroutineId = context.get((CoroutineContext.Key<CoroutineId>)CoroutineId.Key);
        this.coroutineId = ((coroutineId != null) ? Long.valueOf(coroutineId.getId()) : null);
        final ContinuationInterceptor continuationInterceptor = context.get((CoroutineContext.Key<ContinuationInterceptor>)ContinuationInterceptor.Key);
        this.dispatcher = ((continuationInterceptor != null) ? continuationInterceptor.toString() : null);
        final CoroutineName coroutineName = context.get((CoroutineContext.Key<CoroutineName>)CoroutineName.Key);
        this.name = ((coroutineName != null) ? coroutineName.getName() : null);
        this.state = source.getState();
        final Thread lastObservedThread = source.lastObservedThread;
        String string = null;
        Label_0132: {
            if (lastObservedThread != null) {
                final Thread.State state = lastObservedThread.getState();
                if (state != null) {
                    string = state.toString();
                    break Label_0132;
                }
            }
            string = null;
        }
        this.lastObservedThreadState = string;
        final Thread lastObservedThread2 = source.lastObservedThread;
        this.lastObservedThreadName = ((lastObservedThread2 != null) ? lastObservedThread2.getName() : null);
        this.lastObservedStackTrace = source.lastObservedStackTrace();
        this.sequenceNumber = source.sequenceNumber;
    }
}
