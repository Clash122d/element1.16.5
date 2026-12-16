// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskRunner;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.Http2;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import java.util.LinkedHashMap;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.Iterator;
import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.util.Map;
import java.util.logging.Logger;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.SuppressSignatureCheck;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J/\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0002\b\u0012J\u0006\u0010\u0013\u001a\u00020\fJ\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0002J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidLog;", "", "()V", "MAX_LOG_LENGTH", "", "configuredLoggers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ljava/util/logging/Logger;", "knownLoggers", "", "", "androidLog", "", "loggerName", "logLevel", "message", "t", "", "androidLog$okhttp", "enable", "enableLogging", "logger", "tag", "loggerTag", "okhttp" })
@SuppressSignatureCheck
public final class AndroidLog
{
    @NotNull
    public static final AndroidLog INSTANCE;
    private static final int MAX_LOG_LENGTH = 4000;
    @NotNull
    private static final CopyOnWriteArraySet<Logger> configuredLoggers;
    @NotNull
    private static final Map<String, String> knownLoggers;
    
    private AndroidLog() {
    }
    
    public final void androidLog$okhttp(@NotNull final String loggerName, final int logLevel, @NotNull final String message, @Nullable final Throwable t) {
        Intrinsics.checkNotNullParameter(loggerName, "loggerName");
        Intrinsics.checkNotNullParameter(message, "message");
        final String tag = this.loggerTag(loggerName);
        if (Log.isLoggable(tag, logLevel)) {
            String logMessage = message;
            if (t != null) {
                logMessage = logMessage + '\n' + Log.getStackTraceString(t);
            }
            for (int i = 0, length = logMessage.length(); i < length; ++i) {
                int newline = StringsKt__StringsKt.indexOf$default(logMessage, '\n', i, false, 4, null);
                newline = ((newline != -1) ? newline : length);
                do {
                    final int end = Math.min(newline, i + 4000);
                    final String s = tag;
                    final String substring = logMessage.substring(i, end);
                    Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
                    Log.println(logLevel, s, substring);
                    i = end;
                } while (i < newline);
            }
        }
    }
    
    private final String loggerTag(final String loggerName) {
        String take;
        if ((take = AndroidLog.knownLoggers.get(loggerName)) == null) {
            take = StringsKt___StringsKt.take(loggerName, 23);
        }
        return take;
    }
    
    public final void enable() {
        for (final Map.Entry entry : AndroidLog.knownLoggers.entrySet()) {
            final String logger = (String)entry.getKey();
            final String tag = (String)entry.getValue();
            this.enableLogging(logger, tag);
        }
    }
    
    private final void enableLogging(final String logger, final String tag) {
        final Logger logger2 = Logger.getLogger(logger);
        if (AndroidLog.configuredLoggers.add(logger2)) {
            logger2.setUseParentHandlers(false);
            logger2.setLevel(Log.isLoggable(tag, 3) ? Level.FINE : (Log.isLoggable(tag, 4) ? Level.INFO : Level.WARNING));
            logger2.addHandler(AndroidLogHandler.INSTANCE);
        }
    }
    
    static {
        INSTANCE = new AndroidLog();
        configuredLoggers = new CopyOnWriteArraySet<Logger>();
        final LinkedHashMap $this$knownLoggers_u24lambda_u240;
        final LinkedHashMap linkedHashMap = $this$knownLoggers_u24lambda_u240 = new LinkedHashMap();
        final int n = 0;
        final Package package1 = OkHttpClient.class.getPackage();
        final String packageName = (package1 != null) ? package1.getName() : null;
        if (packageName != null) {
            $this$knownLoggers_u24lambda_u240.put(packageName, "OkHttp");
        }
        final Map map = $this$knownLoggers_u24lambda_u240;
        final String name = OkHttpClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "OkHttpClient::class.java.name");
        map.put(name, "okhttp.OkHttpClient");
        final Map map2 = $this$knownLoggers_u24lambda_u240;
        final String name2 = Http2.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "Http2::class.java.name");
        map2.put(name2, "okhttp.Http2");
        final Map map3 = $this$knownLoggers_u24lambda_u240;
        final String name3 = TaskRunner.class.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "TaskRunner::class.java.name");
        map3.put(name3, "okhttp.TaskRunner");
        $this$knownLoggers_u24lambda_u240.put("ru.elementcraft.commons.__libraries__.okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        knownLoggers = MapsKt__MapsKt.toMap((Map<?, ?>)linkedHashMap);
    }
}
