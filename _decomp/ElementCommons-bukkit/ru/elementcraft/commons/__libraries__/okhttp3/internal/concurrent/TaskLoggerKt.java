// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent;

import java.util.logging.Logger;
import java.util.Arrays;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.InlineMarker;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 2, xi = 48, d1 = { "\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0002\u001a5\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000eH\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a*\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0080\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012" }, d2 = { "formatDuration", "", "ns", "", "log", "", "task", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;", "queue", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;", "message", "logElapsed", "T", "block", "Lkotlin/Function0;", "(Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "taskLog", "messageBlock", "okhttp" })
public final class TaskLoggerKt
{
    public static final void taskLog(@NotNull final Task task, @NotNull final TaskQueue queue, @NotNull final Function0<String> messageBlock) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(messageBlock, "messageBlock");
        final int $i$f$taskLog = 0;
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            log(task, queue, messageBlock.invoke());
        }
    }
    
    public static final <T> T logElapsed(@NotNull final Task task, @NotNull final TaskQueue queue, @NotNull final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$logElapsed = 0;
        long startNs = -1L;
        final boolean loggingEnabled = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
        if (loggingEnabled) {
            startNs = queue.getTaskRunner$okhttp().getBackend().nanoTime();
            log(task, queue, "starting");
        }
        boolean completedNormally = false;
        try {
            final Object result = block.invoke();
            completedNormally = true;
            final Object o = result;
            InlineMarker.finallyStart(1);
            if (loggingEnabled) {
                final long elapsedNs = queue.getTaskRunner$okhttp().getBackend().nanoTime() - startNs;
                log(task, queue, "finished run in " + formatDuration(elapsedNs));
            }
            InlineMarker.finallyEnd(1);
            return (T)o;
        }
        finally {
            InlineMarker.finallyStart(1);
            if (loggingEnabled) {
                final long elapsedNs2 = queue.getTaskRunner$okhttp().getBackend().nanoTime() - startNs;
                if (completedNormally) {
                    log(task, queue, "finished run in " + formatDuration(elapsedNs2));
                }
                else {
                    log(task, queue, "failed a run in " + formatDuration(elapsedNs2));
                }
            }
            InlineMarker.finallyEnd(1);
        }
    }
    
    private static final void log(final Task task, final TaskQueue queue, final String message) {
        final Logger logger = TaskRunner.Companion.getLogger();
        final StringBuilder append = new StringBuilder().append(queue.getName$okhttp()).append(' ');
        final StringCompanionObject instance = StringCompanionObject.INSTANCE;
        final String format = "%-22s";
        final Object[] original = { message };
        final String format2 = String.format(format, Arrays.copyOf(original, original.length));
        Intrinsics.checkNotNullExpressionValue(format2, "format(format, *args)");
        logger.fine(append.append(format2).append(": ").append(task.getName()).toString());
    }
    
    @NotNull
    public static final String formatDuration(final long ns) {
        final String s = (ns <= -999500000L) ? ((ns - 500000000) / 1000000000 + " s ") : ((ns <= -999500L) ? ((ns - 500000) / 1000000 + " ms") : ((ns <= 0L) ? ((ns - 500) / 1000 + " µs") : ((ns < 999500L) ? ((ns + 500) / 1000 + " µs") : ((ns < 999500000L) ? ((ns + 500000) / 1000000 + " ms") : ((ns + 500000000) / 1000000000 + " s ")))));
        final StringCompanionObject instance = StringCompanionObject.INSTANCE;
        final String format = "%6s";
        final Object[] original = { s };
        final String format2 = String.format(format, Arrays.copyOf(original, original.length));
        Intrinsics.checkNotNullExpressionValue(format2, "format(format, *args)");
        return format2;
    }
}
