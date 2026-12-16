// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.timer;

import org.slf4j.LoggerFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.util.TimerTask;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020	H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006
                                                   """ }, d2 = { "Lru/elementcraft/commons/universal/timer/TimerTaskWrapper;", "Ljava/util/TimerTask;", "runnable", "Lru/elementcraft/commons/universal/timer/TimerRunnable;", "<init>", "(Lru/elementcraft/commons/universal/timer/TimerRunnable;)V", "run", "", "cancel", "", "universal" })
public final class TimerTaskWrapper extends TimerTask
{
    @NotNull
    private final TimerRunnable runnable;
    
    public TimerTaskWrapper(@NotNull final TimerRunnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.runnable = runnable;
    }
    
    @Override
    public void run() {
        try {
            this.runnable.run();
        }
        catch (final Throwable e) {
            LoggerFactory.getLogger((Class)this.getClass()).error("Unhandled exception during TimerTask running", e);
        }
    }
    
    @Override
    public boolean cancel() {
        final boolean result = super.cancel();
        try {
            this.runnable.cancel();
        }
        catch (final Throwable e) {
            LoggerFactory.getLogger((Class)this.getClass()).error("Unhandled exception during TimerTask cancelling", e);
        }
        return result;
    }
}
