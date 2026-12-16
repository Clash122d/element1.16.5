// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.util;

import org.slf4j.Marker;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.slf4j.Logger;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000>
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0011
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0003
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   \b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010	\u001a\u00020
                                                   H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J)\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0015J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010	\u001a\u00020
                                                   2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\bH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J1\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u001aJ \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u001b\u001a\u00020
                                                   H\u0016J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u001c\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J)\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0015J\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020
                                                   2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\bH\u0016J \u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J(\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J1\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u001aJ \u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u001d\u001a\u00020
                                                   H\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u001e\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J)\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0015J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001d\u001a\u00020
                                                   2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\bH\u0016J \u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J(\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J1\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u001aJ \u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020
                                                   H\u0016J\u0010\u0010 \u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010 \u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J)\u0010 \u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0015J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001f\u001a\u00020
                                                   2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\bH\u0016J \u0010 \u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J(\u0010 \u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J1\u0010 \u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u001aJ \u0010 \u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010!\u001a\u00020
                                                   H\u0016J\u0010\u0010"\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0018\u0010"\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010"\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J)\u0010"\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0015J\u0018\u0010"\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010!\u001a\u00020
                                                   2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\bH\u0016J \u0010"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J(\u0010"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J1\u0010"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0013\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00100\u0014"\u00020\u0010H\u0016¢\u0006\u0002\u0010\u001aJ \u0010"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0014\u0010\u0002\u001a\u00020\u0001X\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006#""" }, d2 = { "Lru/elementcraft/commons/universal/util/LoggerWrapper;", "Lorg/slf4j/Logger;", "logger", "<init>", "(Lorg/slf4j/Logger;)V", "getLogger", "()Lorg/slf4j/Logger;", "getName", "", "isTraceEnabled", "", "trace", "", "msg", "format", "arg", "", "arg1", "arg2", "arguments", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "t", "", "marker", "Lorg/slf4j/Marker;", "(Lorg/slf4j/Marker;Ljava/lang/String;[Ljava/lang/Object;)V", "isDebugEnabled", "debug", "isInfoEnabled", "info", "isWarnEnabled", "warn", "isErrorEnabled", "error", "universal" })
public class LoggerWrapper implements Logger
{
    @NotNull
    private final Logger logger;
    
    public LoggerWrapper(@NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }
    
    @NotNull
    protected final Logger getLogger() {
        return this.logger;
    }
    
    @NotNull
    public String getName() {
        final String name = this.logger.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
    
    public boolean isTraceEnabled() {
        return this.logger.isTraceEnabled();
    }
    
    public void trace(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.trace(msg);
    }
    
    public void trace(@NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.trace(format, arg);
    }
    
    public void trace(@NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.trace(format, arg1, arg2);
    }
    
    public void trace(@NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.trace(format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void trace(@NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.trace(msg, t);
    }
    
    public boolean isTraceEnabled(@NotNull final Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        return this.logger.isTraceEnabled(marker);
    }
    
    public void trace(@NotNull final Marker marker, @NotNull final String msg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.trace(marker, msg);
    }
    
    public void trace(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.trace(marker, format, arg);
    }
    
    public void trace(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.trace(marker, format, arg1, arg2);
    }
    
    public void trace(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.trace(marker, format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void trace(@NotNull final Marker marker, @NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.trace(marker, msg, t);
    }
    
    public boolean isDebugEnabled() {
        return this.logger.isDebugEnabled();
    }
    
    public void debug(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.debug(msg);
    }
    
    public void debug(@NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.debug(format, arg);
    }
    
    public void debug(@NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.debug(format, arg1, arg2);
    }
    
    public void debug(@NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.debug(format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void debug(@NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.debug(msg, t);
    }
    
    public boolean isDebugEnabled(@NotNull final Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        return this.logger.isDebugEnabled(marker);
    }
    
    public void debug(@NotNull final Marker marker, @NotNull final String msg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.debug(marker, msg);
    }
    
    public void debug(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.debug(marker, format, arg);
    }
    
    public void debug(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.debug(marker, format, arg1, arg2);
    }
    
    public void debug(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.debug(marker, format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void debug(@NotNull final Marker marker, @NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.debug(marker, msg, t);
    }
    
    public boolean isInfoEnabled() {
        return this.logger.isInfoEnabled();
    }
    
    public void info(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.info(msg);
    }
    
    public void info(@NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.info(format, arg);
    }
    
    public void info(@NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.info(format, arg1, arg2);
    }
    
    public void info(@NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.info(format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void info(@NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.info(msg, t);
    }
    
    public boolean isInfoEnabled(@NotNull final Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        return this.logger.isInfoEnabled(marker);
    }
    
    public void info(@NotNull final Marker marker, @NotNull final String msg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.info(marker, msg);
    }
    
    public void info(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.info(marker, format, arg);
    }
    
    public void info(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.info(marker, format, arg1, arg2);
    }
    
    public void info(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.info(marker, format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void info(@NotNull final Marker marker, @NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.info(marker, msg, t);
    }
    
    public boolean isWarnEnabled() {
        return this.logger.isWarnEnabled();
    }
    
    public void warn(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.warn(msg);
    }
    
    public void warn(@NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.warn(format, arg);
    }
    
    public void warn(@NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.warn(format, arg1, arg2);
    }
    
    public void warn(@NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.warn(format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void warn(@NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.warn(msg, t);
    }
    
    public boolean isWarnEnabled(@NotNull final Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        return this.logger.isWarnEnabled(marker);
    }
    
    public void warn(@NotNull final Marker marker, @NotNull final String msg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.warn(marker, msg);
    }
    
    public void warn(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.warn(marker, format, arg);
    }
    
    public void warn(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.warn(marker, format, arg1, arg2);
    }
    
    public void warn(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.warn(marker, format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void warn(@NotNull final Marker marker, @NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.warn(marker, msg, t);
    }
    
    public boolean isErrorEnabled() {
        return this.logger.isErrorEnabled();
    }
    
    public void error(@NotNull final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.error(msg);
    }
    
    public void error(@NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.error(format, arg);
    }
    
    public void error(@NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.error(format, arg1, arg2);
    }
    
    public void error(@NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.error(format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void error(@NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.error(msg, t);
    }
    
    public boolean isErrorEnabled(@NotNull final Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        return this.logger.isErrorEnabled(marker);
    }
    
    public void error(@NotNull final Marker marker, @NotNull final String msg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.logger.error(marker, msg);
    }
    
    public void error(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.logger.error(marker, format, arg);
    }
    
    public void error(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object arg1, @NotNull final Object arg2) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        Intrinsics.checkNotNullParameter(arg2, "arg2");
        this.logger.error(marker, format, arg1, arg2);
    }
    
    public void error(@NotNull final Marker marker, @NotNull final String format, @NotNull final Object... arguments) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.logger.error(marker, format, Arrays.copyOf(arguments, arguments.length));
    }
    
    public void error(@NotNull final Marker marker, @NotNull final String msg, @NotNull final Throwable t) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t, "t");
        this.logger.error(marker, msg, t);
    }
}
