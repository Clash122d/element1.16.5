// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StartedWhileSubscribed;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingStarted;", "stopTimeout", "", "replayExpiration", "(JJ)V", "command", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingCommand;", "subscriptionCount", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow;", "", "equals", "", "other", "", "hashCode", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class StartedWhileSubscribed implements SharingStarted
{
    private final long stopTimeout;
    private final long replayExpiration;
    
    @NotNull
    @Override
    public Flow<SharingCommand> command(@NotNull final StateFlow<Integer> subscriptionCount) {
        return FlowKt.distinctUntilChanged(FlowKt.dropWhile(FlowKt.transformLatest((Flow<?>)subscriptionCount, (Function3<? super FlowCollector<? super SharingCommand>, ? super Object, ? super Continuation<? super Unit>, ?>)new StartedWhileSubscribed$command.StartedWhileSubscribed$command$1(this, (Continuation)null)), (Function2<? super SharingCommand, ? super Continuation<? super Boolean>, ?>)new StartedWhileSubscribed$command.StartedWhileSubscribed$command$2((Continuation)null)));
    }
    
    @NotNull
    @Override
    public String toString() {
        final List $this$buildList;
        final List<Object> builder = $this$buildList = CollectionsKt__CollectionsJVMKt.createListBuilder(2);
        final int n = 0;
        if (this.stopTimeout > 0L) {
            $this$buildList.add("stopTimeout=" + this.stopTimeout + "ms");
        }
        if (this.replayExpiration < Long.MAX_VALUE) {
            $this$buildList.add("replayExpiration=" + this.replayExpiration + "ms");
        }
        final List params = CollectionsKt__CollectionsJVMKt.build(builder);
        return "SharingStarted.WhileSubscribed(" + CollectionsKt___CollectionsKt.joinToString$default(params, null, null, null, 0, null, null, 63, null) + ')';
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof StartedWhileSubscribed && this.stopTimeout == ((StartedWhileSubscribed)other).stopTimeout && this.replayExpiration == ((StartedWhileSubscribed)other).replayExpiration;
    }
    
    @Override
    public int hashCode() {
        return Long.valueOf(this.stopTimeout).hashCode() * 31 + Long.valueOf(this.replayExpiration).hashCode();
    }
    
    public StartedWhileSubscribed(final long stopTimeout, final long replayExpiration) {
        this.stopTimeout = stopTimeout;
        this.replayExpiration = replayExpiration;
        if (this.stopTimeout < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("stopTimeout(" + this.stopTimeout + " ms) cannot be negative").toString());
        }
        if (this.replayExpiration < 0L) {
            final int n2 = 0;
            throw new IllegalArgumentException(("replayExpiration(" + this.replayExpiration + " ms) cannot be negative").toString());
        }
    }
}
