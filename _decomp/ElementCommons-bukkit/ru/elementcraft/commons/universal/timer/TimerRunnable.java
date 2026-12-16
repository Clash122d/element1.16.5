// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.timer;

import org.jetbrains.annotations.NotNull;
import java.util.TimerTask;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0018
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\u0007\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/commons/universal/timer/TimerRunnable;", "", "run", "", "cancel", "wrap", "Ljava/util/TimerTask;", "universal" })
public interface TimerRunnable
{
    void run() throws Throwable;
    
    default void cancel() throws Throwable {
    }
    
    @NotNull
    default TimerTask wrap() {
        return new TimerTaskWrapper(this);
    }
}
