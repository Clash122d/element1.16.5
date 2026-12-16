// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StartedLazily;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingStarted;", "()V", "command", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingCommand;", "subscriptionCount", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow;", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class StartedLazily implements SharingStarted
{
    @NotNull
    @Override
    public Flow<SharingCommand> command(@NotNull final StateFlow<Integer> subscriptionCount) {
        return FlowKt.flow((Function2<? super FlowCollector<? super SharingCommand>, ? super Continuation<? super Unit>, ?>)new StartedLazily$command.StartedLazily$command$1((StateFlow)subscriptionCount, (Continuation)null));
    }
    
    @NotNull
    @Override
    public String toString() {
        return "SharingStarted.Lazily";
    }
    
    public StartedLazily() {
    }
}
