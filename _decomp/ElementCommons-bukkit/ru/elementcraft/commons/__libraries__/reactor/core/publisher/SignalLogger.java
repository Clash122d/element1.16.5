// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.Objects;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import java.util.concurrent.atomic.AtomicLong;

final class SignalLogger<IN> implements SignalPeek<IN>
{
    static final int CONTEXT_PARENT = 256;
    static final int SUBSCRIBE = 128;
    static final int ON_SUBSCRIBE = 64;
    static final int ON_NEXT = 32;
    static final int ON_ERROR = 16;
    static final int ON_COMPLETE = 8;
    static final int REQUEST = 4;
    static final int CANCEL = 2;
    static final int AFTER_TERMINATE = 1;
    static final int ALL = 510;
    static final AtomicLong IDS;
    final CorePublisher<IN> source;
    final Logger log;
    final boolean fuseable;
    final int options;
    final Level level;
    final String operatorLine;
    final long id;
    static final String LOG_TEMPLATE = "{}({})";
    static final String LOG_TEMPLATE_FUSEABLE = "| {}({})";
    
    SignalLogger(final CorePublisher<IN> source, @Nullable final String category, final Level level, final boolean correlateStack, final SignalType... options) {
        this(source, category, level, correlateStack, Loggers::getLogger, options);
    }
    
    SignalLogger(final CorePublisher<IN> source, @Nullable String category, final Level level, final boolean correlateStack, final Function<String, Logger> loggerSupplier, @Nullable final SignalType... options) {
        this.source = Objects.requireNonNull(source, "source");
        this.id = SignalLogger.IDS.getAndIncrement();
        this.fuseable = (source instanceof Fuseable);
        if (correlateStack) {
            this.operatorLine = Traces.extractOperatorAssemblyInformation(Traces.callSiteSupplierFactory.get().get());
        }
        else {
            this.operatorLine = null;
        }
        final boolean generated = category == null || category.isEmpty() || category.endsWith(".");
        category = ((generated && category == null) ? "ru.elementcraft.commons.__libraries__.reactor." : category);
        if (generated) {
            if (source instanceof Mono) {
                category = category + "Mono." + source.getClass().getSimpleName().replace("Mono", "");
            }
            else if (source instanceof ParallelFlux) {
                category = category + "Parallel." + source.getClass().getSimpleName().replace("Parallel", "");
            }
            else {
                category = category + "Flux." + source.getClass().getSimpleName().replace("Flux", "");
            }
            category = category + "." + this.id;
        }
        this.log = loggerSupplier.apply(category);
        this.level = level;
        if (options == null || options.length == 0) {
            this.options = 510;
        }
        else {
            int opts = 0;
            for (final SignalType option : options) {
                if (option == SignalType.CANCEL) {
                    opts |= 0x2;
                }
                else if (option == SignalType.CURRENT_CONTEXT) {
                    opts |= 0x100;
                }
                else if (option == SignalType.ON_SUBSCRIBE) {
                    opts |= 0x40;
                }
                else if (option == SignalType.REQUEST) {
                    opts |= 0x4;
                }
                else if (option == SignalType.ON_NEXT) {
                    opts |= 0x20;
                }
                else if (option == SignalType.ON_ERROR) {
                    opts |= 0x10;
                }
                else if (option == SignalType.ON_COMPLETE) {
                    opts |= 0x8;
                }
                else if (option == SignalType.SUBSCRIBE) {
                    opts |= 0x80;
                }
                else if (option == SignalType.AFTER_TERMINATE) {
                    opts |= 0x1;
                }
            }
            this.options = opts;
        }
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PARENT) {
            return this.source;
        }
        return null;
    }
    
    void log(final SignalType signalType, final Object signalValue) {
        String line = this.fuseable ? "| {}({})" : "{}({})";
        if (this.operatorLine != null) {
            line = line + " " + this.operatorLine;
        }
        if (this.level == Level.FINEST) {
            this.log.trace(line, signalType, signalValue);
        }
        else if (this.level == Level.FINE) {
            this.log.debug(line, signalType, signalValue);
        }
        else if (this.level == Level.INFO) {
            this.log.info(line, signalType, signalValue);
        }
        else if (this.level == Level.WARNING) {
            this.log.warn(line, signalType, signalValue);
        }
        else if (this.level == Level.SEVERE) {
            this.log.error(line, signalType, signalValue);
        }
    }
    
    void safeLog(final SignalType signalType, Object signalValue) {
        if (signalValue instanceof Fuseable.QueueSubscription) {
            signalValue = String.valueOf(signalValue);
            if (this.log.isDebugEnabled()) {
                this.log.debug("A Fuseable Subscription has been passed to the logging framework, this is generally a sign of a misplaced log(), eg. 'window(2).log()' instead of 'window(2).flatMap(w -> w.log())'");
            }
        }
        try {
            this.log(signalType, signalValue);
        }
        catch (final UnsupportedOperationException uoe) {
            this.log(signalType, String.valueOf(signalValue));
            if (this.log.isDebugEnabled()) {
                this.log.debug("UnsupportedOperationException has been raised by the logging framework, does your log() placement make sense? eg. 'window(2).log()' instead of 'window(2).flatMap(w -> w.log())'", uoe);
            }
        }
    }
    
    static String subscriptionAsString(@Nullable final Subscription s) {
        if (s == null) {
            return "null subscription";
        }
        final StringBuilder asString = new StringBuilder();
        if (s instanceof Fuseable.SynchronousSubscription) {
            asString.append("[Synchronous Fuseable] ");
        }
        else if (s instanceof Fuseable.QueueSubscription) {
            asString.append("[Fuseable] ");
        }
        final Class<? extends Subscription> clazz = s.getClass();
        String name = clazz.getCanonicalName();
        if (name == null) {
            name = clazz.getName();
        }
        name = name.replaceFirst(clazz.getPackage().getName() + ".", "");
        asString.append(name);
        return asString.toString();
    }
    
    @Nullable
    @Override
    public Consumer<? super Subscription> onSubscribeCall() {
        if ((this.options & 0x40) == 0x40 && (this.level != Level.INFO || this.log.isInfoEnabled())) {
            return s -> this.log(SignalType.ON_SUBSCRIBE, subscriptionAsString(s));
        }
        return null;
    }
    
    @Nullable
    @Override
    public Consumer<? super Context> onCurrentContextCall() {
        if ((this.options & 0x100) == 0x100 && ((this.level == Level.FINE && this.log.isDebugEnabled()) || (this.level == Level.FINEST && this.log.isTraceEnabled()))) {
            return c -> this.log(SignalType.CURRENT_CONTEXT, c);
        }
        return null;
    }
    
    @Nullable
    @Override
    public Consumer<? super IN> onNextCall() {
        if ((this.options & 0x20) == 0x20 && (this.level != Level.INFO || this.log.isInfoEnabled())) {
            return d -> this.safeLog(SignalType.ON_NEXT, d);
        }
        return null;
    }
    
    @Nullable
    @Override
    public Consumer<? super Throwable> onErrorCall() {
        final boolean shouldLogAsDebug = this.level == Level.FINE && this.log.isDebugEnabled();
        final boolean shouldLogAsTrace = this.level == Level.FINEST && this.log.isTraceEnabled();
        final boolean shouldLogAsError = this.level != Level.FINE && this.level != Level.FINEST && this.log.isErrorEnabled();
        if ((this.options & 0x10) != 0x10 || (!shouldLogAsError && !shouldLogAsDebug && !shouldLogAsTrace)) {
            return null;
        }
        String line = this.fuseable ? "| {}({})" : "{}({})";
        if (this.operatorLine != null) {
            line = line + " " + this.operatorLine;
        }
        final String s = line;
        if (shouldLogAsTrace) {
            return e -> {
                this.log.trace(s, SignalType.ON_ERROR, e, this.source);
                this.log.trace("", e);
                return;
            };
        }
        if (shouldLogAsDebug) {
            return e -> {
                this.log.debug(s, SignalType.ON_ERROR, e, this.source);
                this.log.debug("", e);
                return;
            };
        }
        return e -> {
            this.log.error(s, SignalType.ON_ERROR, e, this.source);
            this.log.error("", e);
        };
    }
    
    @Nullable
    @Override
    public Runnable onCompleteCall() {
        if ((this.options & 0x8) == 0x8 && (this.level != Level.INFO || this.log.isInfoEnabled())) {
            return () -> this.log(SignalType.ON_COMPLETE, "");
        }
        return null;
    }
    
    @Nullable
    @Override
    public Runnable onAfterTerminateCall() {
        if ((this.options & 0x1) == 0x1 && (this.level != Level.INFO || this.log.isInfoEnabled())) {
            return () -> this.log(SignalType.AFTER_TERMINATE, "");
        }
        return null;
    }
    
    @Nullable
    @Override
    public LongConsumer onRequestCall() {
        if ((this.options & 0x4) == 0x4 && (this.level != Level.INFO || this.log.isInfoEnabled())) {
            return n -> this.log(SignalType.REQUEST, (Long.MAX_VALUE == n) ? "unbounded" : Long.valueOf(n));
        }
        return null;
    }
    
    @Nullable
    @Override
    public Runnable onCancelCall() {
        if ((this.options & 0x2) == 0x2 && (this.level != Level.INFO || this.log.isInfoEnabled())) {
            return () -> this.log(SignalType.CANCEL, "");
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "/loggers/" + this.log.getName() + "/" + this.id;
    }
    
    static {
        IDS = new AtomicLong(1L);
    }
}
