// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android;

import kotlin.jvm.internal.Intrinsics;
import java.util.logging.LogRecord;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.util.logging.Handler;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidLogHandler;", "Ljava/util/logging/Handler;", "()V", "close", "", "flush", "publish", "record", "Ljava/util/logging/LogRecord;", "okhttp" })
public final class AndroidLogHandler extends Handler
{
    @NotNull
    public static final AndroidLogHandler INSTANCE;
    
    private AndroidLogHandler() {
    }
    
    @Override
    public void publish(@NotNull final LogRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        final AndroidLog instance = AndroidLog.INSTANCE;
        final String loggerName = record.getLoggerName();
        Intrinsics.checkNotNullExpressionValue(loggerName, "record.loggerName");
        final int access$getAndroidLevel = AndroidLogKt.access$getAndroidLevel(record);
        final String message = record.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "record.message");
        instance.androidLog$okhttp(loggerName, access$getAndroidLevel, message, record.getThrown());
    }
    
    @Override
    public void flush() {
    }
    
    @Override
    public void close() {
    }
    
    static {
        INSTANCE = new AndroidLogHandler();
    }
}
