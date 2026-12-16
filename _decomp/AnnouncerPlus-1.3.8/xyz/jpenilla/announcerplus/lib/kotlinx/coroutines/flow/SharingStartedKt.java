// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import xyz.jpenilla.announcerplus.lib.kotlin.time.ExperimentalTime;
import xyz.jpenilla.announcerplus.lib.kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007\u00f8\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b" }, d2 = { "WhileSubscribed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingStarted;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingStarted$Companion;", "stopTimeout", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "replayExpiration", "WhileSubscribed-9tZugJw", "(Lkotlinx/coroutines/flow/SharingStarted$Companion;DD)Lkotlinx/coroutines/flow/SharingStarted;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class SharingStartedKt
{
    @ExperimentalTime
    @NotNull
    public static final SharingStarted WhileSubscribed-9tZugJw(@NotNull final SharingStarted.Companion $this$WhileSubscribed, final double stopTimeout, final double replayExpiration) {
        return new StartedWhileSubscribed(Duration.toLongMilliseconds-impl(stopTimeout), Duration.toLongMilliseconds-impl(replayExpiration));
    }
}
