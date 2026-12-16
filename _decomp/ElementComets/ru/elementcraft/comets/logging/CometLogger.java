// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.logging;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import kotlin.text.StringsKt;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAccessor;
import org.slf4j.helpers.MessageFormatter;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Suppliers;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import org.slf4j.Logger;
import java.util.concurrent.Executors;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.ExecutorService;
import java.time.format.DateTimeFormatter;
import java.nio.file.Path;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import ru.elementcraft.commons.universal.util.LoggerWrapper;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000Z
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u0003
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0011
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J)\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u001b\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00180\u001c"\u00020\u0018H\u0016¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130 H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010	\u001a
                                                    \u000b*\u0004\u0018\u00010
                                                   0
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\f\u001a
                                                    \u000b*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\u000e\u001a
                                                    \u000b*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006!""" }, d2 = { "Lru/elementcraft/comets/logging/CometLogger;", "Lru/elementcraft/commons/universal/util/LoggerWrapper;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;)V", "logsFile", "Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "dateTimeFormatter", "Ljava/time/format/DateTimeFormatter;", "logWriter", "Ljava/util/concurrent/ExecutorService;", "debug", "", "msg", "", "t", "", "format", "arg", "", "arg1", "arg2", "arguments", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "overriddenDebug", "logCreator", "Ljava/util/function/Supplier;", "element-comets" })
public final class CometLogger extends LoggerWrapper
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final Path logsFile;
    private final DateTimeFormatter dateTimeFormatter;
    private final ExecutorService logWriter;
    
    @Inject
    public CometLogger(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        final Logger slf4JLogger = plugin.getSLF4JLogger();
        Intrinsics.checkNotNullExpressionValue((Object)slf4JLogger, "getSLF4JLogger(...)");
        super(slf4JLogger);
        this.configurationProvider = configurationProvider;
        this.logsFile = Path.of(plugin.getDataFolder().getAbsolutePath(), "logs.txt");
        this.dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss", new Locale("ru", "RU"));
        this.logWriter = Executors.newSingleThreadExecutor();
    }
    
    public void debug(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter((Object)msg, "msg");
        final ru.elementcraft.commons.__libraries__.com.google.common.base.Supplier ofInstance = Suppliers.ofInstance((Object)msg);
        Intrinsics.checkNotNullExpressionValue((Object)ofInstance, "ofInstance(...)");
        this.overriddenDebug((Supplier<String>)ofInstance);
    }
    
    public void debug(@NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter((Object)msg, "msg");
        Intrinsics.checkNotNullParameter((Object)t, "t");
        this.overriddenDebug(CometLogger::debug$lambda$0);
    }
    
    public void debug(@NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter((Object)format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.overriddenDebug(CometLogger::debug$lambda$1);
    }
    
    public void debug(@NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter((Object)format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.overriddenDebug(CometLogger::debug$lambda$2);
    }
    
    public void debug(@NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter((Object)format, "format");
        Intrinsics.checkNotNullParameter((Object)arguments, "arguments");
        this.overriddenDebug(CometLogger::debug$lambda$3);
    }
    
    private final void overriddenDebug(final Supplier<String> logCreator) {
        final String value = logCreator.get();
        Intrinsics.checkNotNullExpressionValue((Object)value, "get(...)");
        final String logString = value;
        if (((Configuration)this.configurationProvider.get()).getDebug()) {
            super.info("[DEBUG] " + logString);
        }
        this.logWriter.submit(CometLogger::overriddenDebug$lambda$4);
    }
    
    private static final String debug$lambda$0(final String $msg, final Throwable $t) {
        return MessageFormatter.format($msg, (Object)$t).getMessage();
    }
    
    private static final String debug$lambda$1(final String $format, final Object $arg) {
        return MessageFormatter.format($format, $arg).getMessage();
    }
    
    private static final String debug$lambda$2(final String $format, final Object $arg1, final Object $arg2) {
        return MessageFormatter.format($format, $arg1, $arg2).getMessage();
    }
    
    private static final String debug$lambda$3(final String $format, final Object[] $arguments) {
        return MessageFormatter.arrayFormat($format, $arguments).getMessage();
    }
    
    private static final void overriddenDebug$lambda$4(final CometLogger this$0, final String $logString) {
        try {
            final String line = StringsKt.trimIndent("\n\n                [" + this$0.dateTimeFormatter.format(LocalDateTime.now()) + "] " + $logString + "\n                ");
            Files.writeString(this$0.logsFile, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }
        catch (final IOException e) {
            this$0.getLogger().error("Failed to write logs to file", (Throwable)e);
        }
    }
}
